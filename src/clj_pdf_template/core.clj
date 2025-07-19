(ns clj-pdf-template.core
  (:require
   [clj-pdf-template.pdf.pdf-maker :as pdf-maker]
   [clojure.edn :as edn]
   [clj-pdf-template.server :as server])
  (:gen-class))


;;TODO offer help if no edn filepath

(defn -main [& args]
  (case (first args)
    "api" (server/start-server)
    "pdf" (pdf-maker/generate-pdf (edn/read-string (slurp (second args)))
                            (nth args 2 "pdf-template-output.pdf"))
    (do
      (println "Usage:")
      (println "  lein run pdf \"path/to/confidential/content.edn\" \"path/to/save/output.pdf\"     ; generate pdf manually ")
      (println "  lein run api      ; start API server"))))
