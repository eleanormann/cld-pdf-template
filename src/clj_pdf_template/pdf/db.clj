(ns clj-pdf-template.pdf.db
  (:require [clojure.java.jdbc :as jdbc]
            [migratus.core :as migratus]))

(def db
  {:dbtype "postgresql"
   :dbname "wtf"
   :host "localhost"
   ;;TODO extract these obvs
   :user "postgres"
   :password "your_password"})

(def migration-config {:store                :database
                       :migration-dir        "migrations/"
                       :init-script          "init.sql" ;script should be located in the :migration-dir path
             ;defaults to true, some databases do not support
             ;schema initialization in a transaction
                       :init-in-transaction? false
                       :migration-table-name "migrations"
                       :db {:dbtype "postgresql"
                            :dbname "wtf"}})

(defn migrate []
  (migratus/init migration-config)
  (migratus/migrate migration-config))

;initialize the database using the 'init.sql' script


;apply pending migrations


;; ;rollback the migration with the latest timestamp
;; (migratus/rollback config)

;; ;bring up migrations matching the ids
;; (migratus/up config 20111206154000)

;; ;bring down migrations matching the ids
;; (migratus/down config 20111206154000)

;;add spec check
(defn group-details [db]
  (group-by :meeting_day (jdbc/query db ["SELECT * FROM group_details WHERE deleted = FALSE ORDER BY location_name"])))

(defn event-details [db]
  (jdbc/query db ["SELECT * FROM events WHERE deleted = FALSE AND now() < event_date ORDER BY id"]))

(defn single-meeting-details [db {:strs [meeting_day meeting_time location_name] :as params}]
  (prn params)
  (jdbc/query db
              ["SELECT * FROM group_details WHERE (?::VARCHAR IS NULL OR meeting_day = ?) 
                AND (?::VARCHAR IS NULL OR meeting_time = ?)
                AND (?::VARCHAR IS NULL OR location_name ILIKE CONCAT('%', ?, '%'))"
               meeting_day meeting_day
               meeting_time meeting_time
               location_name location_name]))
