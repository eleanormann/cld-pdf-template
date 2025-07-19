(ns clj-pdf-template.utils 
  (:require
   [java-time.api :as jt]))

(defn version
  "Month and year of release, set to one week from now"
  ([]
   (version " "))
  ([separator]
   (jt/format (str "MMMM" separator "YYYY")
              (jt/plus (jt/local-date) (jt/weeks 1)))))