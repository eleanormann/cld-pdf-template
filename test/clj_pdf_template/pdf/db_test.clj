(ns clj-pdf-template.pdf.db-test
  (:require
   [clj-pdf-template.pdf.db :as db]
   [clojure.test :refer [deftest is]]))

(deftest single-meeting-details-test
  (let [groups (db/select-group db/db {"meeting_day" "Friday"
                                           "meeting_time" "7.30-9.00pm"
                                           "location_name" "MATLOCK"})]
    (is (= 1 (count groups)))
    (is (= "MATLOCK" (-> groups first :location_name)))))