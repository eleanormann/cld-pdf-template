(ns clj-pdf-template.pdf.db-test
  (:require
   [clj-pdf-template.pdf.db :as db]
   [clojure.test :refer [deftest is]]))

(def db-test
  {:dbtype "postgresql"
   :dbname (System/getenv "DB_NAME_TEST")
   :host (System/getenv "DB_HOST_TEST")
   :user (System/getenv "DB_USER_TEST")
   :password (System/getenv "DB_PASSWORD_TEST")})

(deftest single-meeting-details-test
  (let [groups (db/select-group db-test {"meeting_day" "Friday"
                                           "meeting_time" "7.30-9.00pm"
                
                                           "location_name" "SAWMILLS"})]
    (is (= 1 (count groups)))
    (is (= "SAWMILLS" (-> groups first :location_name)))))