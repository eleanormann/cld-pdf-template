(ns clj-pdf-template.pdf.contacts 
  (:require
   [clojure.spec.alpha :as s]))

(s/def ::header-text string?)
(s/def ::contacts (s/keys :req-un [::header-text]))

(defn contacts-cell
  [{header-text :header-text}]
  [:table {:leading 15}
   [[:cell {:size 9} header-text]]
   [(into [:cell {:size 11 :rowspan 6}]
          (apply concat
                 (repeat 7 ["Name:"
                            [:spacer {:leading 20}]
                            "Tel:"
                            [:spacer {:leading 20}]
                            [:line {:dotted true}]
                            [:spacer {:leading 20}]])))]])
