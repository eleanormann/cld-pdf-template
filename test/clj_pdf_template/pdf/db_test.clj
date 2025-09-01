(ns clj-pdf-template.pdf.db-test
  (:require
   [clj-pdf-template.pdf.db :as db]
   [clojure.test :refer [deftest is]]))

(def db-test
  {:dbtype "postgresql"
   :dbname "wtf_dev"
   :host "localhost"
   ;;TODO extract these obvs
   :user "postgres"
   :password "your_password"})

(deftest single-meeting-details-test
  (is (= "Sawmills" (db/single-meeting-details db-test {
                                                       ; "meeting_day" "Friday"
                                                        ;"meeting_time" "7.30-9.00pm"
                                                        
                                                        "location_name" "SAWMILLS"}))))