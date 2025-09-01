(ns clj-pdf-template.api.server
  (:require [clj-pdf-template.api.api :refer [app]]
            [ring.adapter.jetty :refer [run-jetty]]))


(defn start-server []
  (println "Starting server on port 3001")
  (run-jetty app {:port 3001 :join? false}))
