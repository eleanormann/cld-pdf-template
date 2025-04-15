(ns clj-pdf-template.frontpage
  (:require
   [clojure.java.io :as io]
   [java-time.api :as jt]))

;TODO injection protection
(defn qr-section [qr-img-filename txt]
  [[[:cell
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
(defn cover-body-section [text]
  [[:cell {:align :center :size 14} 
    (str "TELEPHONE SERVICE" "\n"
         "01332 492 421" "\n"
         "8.00am to 10pm" "\n")
    [:spacer {:leading 10}]
    (str "NATIONAL HELPLINE" "\n"
         "0800 9177 650")]])

;;TODO need to fix some section heights
(defn cover-cell [logo-section title-section body-section qr-section]
  (into
   [:table
    logo-section
    title-section
    body-section]
   [[[:cell
      [:image
       {:width 90 :height 90 :align :center}
       (javax.imageio.ImageIO/read
        (-> "frame.png" io/resource io/file))]]]
    [[:cell {:size 10 :align :center :leading 10} "yo ho ho"]]
    [[:cell {:size 12 :align :center :leading 20} (jt/format "MMMM YYYY" (jt/local-date))]]])
  )



(defn front-page
  [{:keys [logo-filename title subtitle body-text qr-code-filename qr-text]}]
  (let [logo (logo-section logo-filename)
        titles (title-section title subtitle)
        body (cover-body-section body-text)
        qr-code (qr-section qr-code-filename qr-text)]
    [:table
     {:columns 5
      :align :center
      :border false
      :widths [31 3 31 3 31]}
     [[:cell]
      [:cell]
      [:cell]
      [:cell]
      (cover-cell logo titles body qr-code)]]))