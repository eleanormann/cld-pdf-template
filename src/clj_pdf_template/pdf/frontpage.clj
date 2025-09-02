(ns clj-pdf-template.pdf.frontpage
  (:require
   [clj-pdf-template.pdf.contacts :as contacts]
   [clj-pdf-template.pdf.cover :as cov]
   [clj-pdf-template.pdf.events :as events]
   [clojure.spec.alpha :as s]
   [clojure.tools.logging :as log]))

(s/def ::frontpage (s/keys :req-un [::events/events ::contacts/contacts ::cov/cover]))

(defn front-page
  [{:keys [cover contacts] :as content}]
  (log/debug "Creating the front page with content:" content)
    [:table
     {:columns 5
      :align :center
      :border false
      :widths [31 3 31 3 31]}
     [events/events-cell
      [:cell]
      (contacts/contacts-cell contacts)
      [:cell]
      (cov/cover-cell cover)]])