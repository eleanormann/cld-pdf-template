(ns clj-pdf-template.frontpage
  (:require
   [clj-pdf-template.contacts :as contacts]
   [clj-pdf-template.cover :as cov]
   [clj-pdf-template.events :as events]))





(defn front-page
  [{:keys [cover contacts notes]}] 
    [:table
     {:columns 5
      :align :center
      :border false
      :widths [31 3 31 3 31]}
     [events/events-cell
      [:cell]
      (contacts/contacts-cell (:header-text contacts))
      [:cell]
      (cov/cover-cell cover)]])