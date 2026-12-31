(ns clj-pdf-template.pdf.christmas 
  (:require
    [clojure.string :as string]))

(defn xmas-opening []
  (when (string/starts-with? "December" (version))
    ))