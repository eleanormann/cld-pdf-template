(ns clj-pdf-template.pdf.cover 
  (:require
   [clojure.java.io :as io]
   [clojure.spec.alpha :as s]
   [clojure.tools.logging :as log]
   [java-time.api :as jt]
   [clj-pdf-template.pdf.qr :as qr]))

;;TODO tighten these specs up
(s/def ::logo-filename string?)
(s/def ::title string?)
(s/def ::subtitle (s/nilable string?))

(s/def ::telephone string?)
(s/def ::national-helpline string?)
(s/def ::body-text (s/keys :req-un [::telephone ::national-helpline]))
(s/def ::qr-code-filename string?)
(s/def ::qr-text string?)

(s/def ::cover (s/keys :req-un [::logo-filename ::title ::subtitle 
                                ::body-text ::qr-code-filename ::qr-text]))

(defn version
  "Month and year of release, set to one week from now"
  ([]
   (version " "))
  ([separator]
   (jt/format (str "MMMM" separator "YYYY")
              (jt/plus (jt/local-date) (jt/weeks 1)))))

(defn load-image [filename]
  (log/info "Adding image with filename:" filename)
  (javax.imageio.ImageIO/read
   (-> filename io/file)))

(defn title-section [title subtitle]
  [[:cell {:align :center :size 12}
    [:paragraph {:style :bold} title]
    [:paragraph subtitle]
    [:spacer {:leading 15}]]])

(defn logo-section [logo-filename]
  [[:cell {:size 12 :rowspan 2}
    [:image
     {:width 90 :height 90 :align :center}
     (load-image logo-filename)]]])

(defn body-section [{:keys [telephone national-helpline]}]
  [[:cell {:align :center :size 14} 
    (str "TELEPHONE SERVICE" "\n"
         telephone "\n"
         "8.00am to 10pm" "\n")
    [:spacer {:leading 10}]
    (str "NATIONAL HELPLINE" "\n"
         national-helpline)]])



(defn cover-cell [{:keys [logo-filename title subtitle body-text qr-url qr-text] :as cover}]
  (log/info "Creating cover with:" cover)
  (into
   [:table
    (logo-section logo-filename)
    (title-section title subtitle)
    (body-section body-text)
    ]
   [[[:cell
      [:image
       {:width 90 :height 90 :align :center}
       (qr/generate-qr qr-url 300)]]]
    [[:cell {:size 10 :align :center :leading 10} qr-text]]
    [[:cell {:size 12 :align :center :leading 20} (version)]]]))
