(ns clj-pdf-template.pdf.listing
  (:require [clj-pdf-template.pdf.db :as db]
            [clj-pdf.core :as pdf]
            [clojure.string :as string]))

(def cell-template
  (pdf/template
   [[:cell [:chunk {:style :bold} $location_name] "\n" $meeting_time]
    [:cell (if (string/blank? $group_name) $address (str $group_name ", " $address))]
    [:cell $codes [:chunk {:style :bold} $xmas_open]]])) ;;could just add this to code instead of db since its 


(comment 
  "This layout will fall apart if multiple listings for one particular day are dropped in favor of another day
   but it seems robust to a single listing change now")

(def columns
  (partition-all 17 (mapcat #(into [[[:cell {:colspan 3 :align :center :style :bold :valign :middle} %]]]
                  (cell-template (get (db/group-details db/db) %)))
           ["Monday" "Tuesday" "Wednesday" "Thursday" "Friday" "Saturday" "Sunday"])))


(def floating-saturday-header?
  (= "Saturday" (-> columns second last first last)))

(defn three-column-format [notes]
  [[:cell (concat [:table {:widths [30 62 8]}] (first columns))]
   [:cell]
   [:cell (concat [:table {:widths [30 62 8]}
                   ;;should do this programmatically
                   [[:cell {:colspan 3 :align :center :valign :middle
                            :style :bold} "Wednesday continued"]]]
                  (if floating-saturday-header?
                    (drop-last (second columns))
                    (second columns)))]
   [:cell]
   [:cell
    (concat [:table {:widths [30 62 8]}
             #_[[:cell {:colspan 3 :align :center :valign :middle
                      :style :bold} "Saturday continued"]]]
            (if floating-saturday-header?
              (conj (last columns) (-> columns second last))
              (last columns))
            [[[:cell {:colspan 3 :rowspan 4}
               [:spacer]
               notes
               [:spacer]
               [:chunk {:style :bold} "* Meeting will go ahead as normal on Christmas Day"]]
              ]])]])

(defn listing-table [{:keys [notes]}]
    [:table
     {:columns 5 :leading 10 :border false
      :padding 1 :widths [31 3 32 5 29]}
     (three-column-format notes)])


