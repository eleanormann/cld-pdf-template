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
       (-> qr-img-filename io/resource io/file))]]]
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
      (-> logo-filename io/resource io/file))]]])

;;TODO create this programatically
(defn body-section [text]
  [[:cell {:align :center :size 14} 
    (str "TELEPHONE SERVICE" "\n"
         "01332 492 421" "\n"
         "8.00am to 10pm" "\n")
    [:spacer {:leading 10}]
    (str "NATIONAL HELPLINE" "\n"
         "0800 9177 650")]])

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
        (-> qr-code-filename io/resource io/file))]]]
    [[:cell {:size 10 :align :center :leading 10} qr-text]]
    [[:cell {:size 12 :align :center :leading 20} (version)]]])
  )

(comment
  
(def cover-cell
  [:table
   [[:cell {:size 12 :rowspan 2}
     [:image
      {:width 90 :height 90 :align :center}
      (javax.imageio.ImageIO/read
       (-> "AA-redrawn-black.jpg" io/resource io/file))]]]
   [[:cell {:align :center :size 12}
     [:paragraph {:style :bold}
      (str "ALCOHOLICS ANONYMOUS" "\n" "WHERE TO FIND")]
     [:paragraph
      "Listing of all AA meetings in Derbyshire Intergroup (day order)"]
     [:spacer 1]]]
   [[:cell {:align :center :size 14}

     (str "TELEPHONE SERVICE" "\n"
          "01332 492 421" "\n"
          "8.00am to 10pm" "\n")
     [:spacer {:leading 10}]
     (str "NATIONAL HELPLINE" "\n"
          "0800 9177 650")]]
   [[:cell
     [:image
      {:width 90 :height 90 :align :center}
      (javax.imageio.ImageIO/read
       (-> "frame.png" io/resource io/file))]]]
   [[:cell {:size 10 :align :center :leading 10} "Scan to access the AA meeting finder online"]]
   [[:cell {:size 12 :align :center :leading 20} (version)]]]))