(ns clj-pdf-template.pdf.listing
  (:require [clj-pdf-template.pdf.db :as db]
            [clj-pdf.core :as pdf]
            [clojure.string :as string]))

(def cell-template
  (pdf/template
   [[:cell [:chunk {:style :bold} $location_name] "\n" $meeting_time]
    [:cell (if (string/blank? $group_name) $address (str $group_name ", " $address))]
    [:cell $codes]]))

(def cells
  (mapcat #(into [[[:cell {:colspan 3 :align :center :style :bold :valign :bottom} %]]]
                 (cell-template (get (db/group-details db/db) %)))
          ["Monday" "Tuesday" "Wednesday" "Thursday" "Friday" "Saturday" "Sunday"]))


(defn listing-table [{:keys [notes]}]
  (let [columns (partition-all 18 cells)]
    [:table
     {:columns 5 :leading 10 :border false
      :padding 1 :widths [31 3 31 3 31]}
     [[:cell (concat [:table {:widths [30 62 8]}] (first columns))]
      [:cell]
      [:cell (concat [:table {:widths [30 62 8]}
                      ;;should do this programmatically
                      [[:cell {:colspan 3 :align :center :style :bold} "Wednesday continued"]]]
                     (drop-last (second columns)))]
      [:cell]
      [:cell
       (concat [:table {:widths [30 62 8]}]
               (conj (last columns) [[:cell {:colspan 3 :align :center :style :bold} "Saturday"]])
               [[[:cell {:colspan 3 :rowspan 3 } 
                  [:spacer]
                  notes]]])]]]))


