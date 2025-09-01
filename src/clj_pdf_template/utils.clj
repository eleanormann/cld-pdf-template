(ns clj-pdf-template.utils 
  (:require
   [java-time.api :as jt]))


(defn date->release-date 
  "Month and year of release, set to one week from now"
  [separator]
  (jt/format (str "MMMM" separator "YYYY")
              (jt/plus (jt/local-date) (jt/weeks 1))))

(defn version []
  (date->release-date " "))

