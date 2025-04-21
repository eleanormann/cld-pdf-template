(ns clj-pdf-template.db
  (:require [clojure.java.jdbc :as jdbc]))

(def db
  {:dbtype "postgresql"
   :dbname "groups"
   :host "localhost"})

;;add spec check
(defn group-details [db]
  (group-by :meeting_day (jdbc/query db ["SELECT * FROM group_details WHERE deleted = FALSE ORDER BY location_name"])))

(defn event-details [db]
  (jdbc/query db ["SELECT * FROM events WHERE deleted = FALSE ORDER BY id"]))
