(ns clj-pdf-template.pdf.db
  (:require [clojure.java.jdbc :as jdbc]))

(def db
  {:dbtype "postgresql"
   ;;extract these for deployment
   :dbname (System/getenv "DB_NAME")
   :host "localhost"
   :user (System/getenv "DB_USER")
   :password (System/getenv "DB_PASSWORD")})

;;add spec check
(defn group-details [db]
  (group-by :meeting_day (jdbc/query db ["SELECT * FROM group_details WHERE deleted = FALSE ORDER BY location_name"])))

(defn event-details [db]
  (jdbc/query db ["SELECT * FROM events WHERE deleted = FALSE AND now() < event_date ORDER BY event_date LIMIT 4" ]))

(defn select-group
  [db {:strs [meeting_day meeting_time location_name]}]
  ;;note that this query will fail with trailing whitespace etc for meeting_day and meeting_time varchars
  (jdbc/query db
              ["SELECT * FROM group_details WHERE (?::VARCHAR IS NULL OR meeting_day = ?) 
                AND (?::VARCHAR IS NULL OR meeting_time = ?)
                AND (?::VARCHAR IS NULL OR location_name ILIKE CONCAT('%', ?, '%'))"
               meeting_day meeting_day
               meeting_time meeting_time
               location_name location_name]))
