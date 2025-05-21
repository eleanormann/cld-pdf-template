(ns clj-pdf-template.cover 
  (:require
   [clojure.java.io :as io]
   [java-time.api :as jt]))


(defn version
  "Month and year of release, set to one week from now"
  ([]
   (version " "))
  ([separator]
   (jt/format (str "MMMM" separator "YYYY")
              (jt/plus (jt/local-date) (jt/weeks 1)))))

;TODO injection protection
(defn qr-section [qr-img-filename txt]
  [
   [[:cell
     [:image
      {:width 90 :height 90 :align :center}
      (javax.imageio.ImageIO/read
       (-> qr-img-filename io/file))]]]
   [[:cell {:size 10 :align :center :leading 10} txt]]])

(defn title-section [title subtitle]
  [[:cell {:align :center :size 12}
    [:paragraph {:style :bold} title]
    [:paragraph subtitle]
    [:spacer {:leading 15}]]])

(defn logo-section [logo-filename]
  [[:cell {:size 12 :rowspan 2}
    [:image
     {:width 90 :height 90 :align :center}
     
     (javax.imageio.ImageIO/read
      (-> logo-filename io/file))]]])

(defn body-section [{:keys [telephone national-helpline]}]
  [[:cell {:align :center :size 14} 
    (str "TELEPHONE SERVICE" "\n"
         telephone "\n"
         "8.00am to 10pm" "\n")
    [:spacer {:leading 10}]
    (str "NATIONAL HELPLINE" "\n"
         national-helpline)]])

;;TODO need to fix some section heights
(defn cover-cell [{:keys [logo-filename title subtitle body-text qr-code-filename qr-text]}]
  (into
   [:table
    (logo-section logo-filename)
    (title-section title subtitle)
    (body-section body-text)
    ;(qr-section qr-code-filename qr-text)
    ]
   [[[:cell
      [:image
       {:width 90 :height 90 :align :center}
       (javax.imageio.ImageIO/read
        (-> qr-code-filename io/file))]]]
    [[:cell {:size 10 :align :center :leading 10} qr-text]]
    [[:cell {:size 12 :align :center :leading 20} (version)]]]))
