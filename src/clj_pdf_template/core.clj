(ns clj-pdf-template.core
  (:require
   [clj-pdf-template.frontpage :as f]
   [clj-pdf-template.listing :as l]
   [clj-pdf.core :as pdf]
   [clojure.edn :as edn]
   [java-time.api :as jt]))

(defn release-date 
  "A rather hacky way to automatically determine release date, assuming it is not released more than a week in advance"
  ([]
   (release-date " "))
  ([separator]
   (jt/format (str "MMMM" separator "YYYY") (jt/plus (jt/local-date) (jt/weeks 1)))))

(defn pdf-maker 
  "Makes a trifold pamphlet of confidential data in a specific format.
   Currently filename must include .pdf as it uses clj-pdf's injection prevention measures"
  ([confidential-content] 
   (pdf-maker confidential-content (str  (release-date "-") "-DRAFT.pdf")))
  ([confidential-content filename]
   (pdf/pdf 
    [{:size          :a4
      :orientation   :landscape
      :font {:size 8}
      :footer false
      :left-margin 15
      :right-margin 15
      :top-margin -20
      :bottom-margin 15}
     (f/front-page confidential-content) 
     [:pagebreak]
     (l/listings-table (:groups confidential-content))] filename)))


(defn -main 
  [& args]
  (pdf-maker (edn/read-string (slurp (first args)))
             (or (second args) 
                 "pdf-template-output.pdf")))