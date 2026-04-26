(ns clj-pdf-template.pdf.events
  (:require [java-time.api :as jt]
            [clojure.string :as string]
            [clj-pdf.core :as pdf]
            [clj-pdf-template.pdf.db :as db]))


(defn long-form-date [date]
  (let [local-date (jt/local-date date)]
    (str (-> local-date jt/day-of-week str string/capitalize) " "
         (jt/format (jt/formatter "d MMMM") local-date))))


(def events-template
  (pdf/template
   [[:chunk {:style :bold} (long-form-date $event_date)]
    (when-not (string/blank? $event_time_formatted)
      (str " " $event_time_formatted))
    [:spacer]
    $event_title
    [:spacer]
    (when-not (string/blank? $secondary_title)
      (str $secondary_title "\n"))

    $address
    [:spacer 2]]))

;;encapsulate this a bit better
(def all-events
  (apply concat (events-template (db/event-details db/db))))

(defn events-cell [{:keys [email]}]
  [:table {:leading 15 :right-margin 10}
   [[:cell {:align :center}
     [:paragraph {:style :bold :size 14} "Forthcoming Events"]
     [:spacer {:leading 15}]]]
   [(into [:cell {:align :left :size 12 :rowspan 4}] all-events)]
   [[:cell {:align :left :size 11}]]
   [[:cell {:align :left :size 11 :right-margin 10} (str "If there are any errors or omissions, please contact " email "\n")]]])

