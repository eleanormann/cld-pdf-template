(ns clj-pdf-template.pdf.pdf-maker 
  (:require
   [clj-pdf-template.pdf.frontpage :as frontpage]
   [clj-pdf-template.pdf.listing :as listing]
   [clj-pdf.core :as pdf]
   [clojure.spec.alpha :as s]
   [clojure.tools.logging :as log]
   [java-time.api :as jt]))

(s/def ::confidential-content any? ;(s/keys :req-un [::frontpage/frontpage ::listing/listing])
  )

(defn release-date
  "A rather hacky way to automatically determine release date, assuming it is not released more than a week in advance"
  ([]
   (release-date " "))
  ([separator]
   (jt/format (str "MMMM" separator "YYYY") (jt/plus (jt/local-date) (jt/weeks 1)))))



(defn generate-pdf
  "Makes a trifold pamphlet of confidential data in a specific format.
   Output is either a filename or an output stream
   Currently filename must include .pdf as it uses clj-pdf's injection prevention measures"
  [confidential-content output]
  (log/info "Creating" output "with" confidential-content)
  (pdf/pdf
   [{:size          :a4
     :orientation   :landscape
     :font {:size 8}
     :footer false
     :left-margin 15
     :right-margin 15
     :top-margin -20
     :bottom-margin 15}
    (frontpage/front-page (:frontpage confidential-content))
    [:pagebreak]
    (listing/listing-table (:listing confidential-content))] output))

(defn generate-pdf-bytes [content]
  (let [bios (java.io.ByteArrayOutputStream.)]
    (log/info "Generating " content)
    (generate-pdf content bios)
    (.toByteArray bios)))
