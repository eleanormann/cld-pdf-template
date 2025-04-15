(ns clj-pdf-template.core-test
  (:require [clojure.test :refer :all]
            [clj-pdf-template.core :as c]))

(deftest ^:integration a-test
  (testing "create pdf"
    (is (nil? (c/pdf-maker {:title (str "SAUSAGE-MAKERS ONLINE" "\n" "WHERE TO FIND")
                            :subtitle "Listing of all Sausage making meet ups in Derbyshire(day order)"
                            :logo-filename "frame.png"
                            :qr-code-filename "frame.png"
                            :qr-text "yo ho ho!"
                            :body-text nil})))))

(comment 
  {:title (str "SAUSAGE-MAKERS ONLINE" "\n" "WHERE TO FIND")
   :subtitle "Listing of all Sausage making meet ups in Derbyshire(day order)"
   :logo-filename "frame.png"
   :qr-code-filename "frame.png"
   :qr-text "yo ho ho!"}
  
  [[:cell {:align :center :size 12}
    [:paragraph {:style :bold}]
    [:paragraph]
    [:spacer ]
    [:spacer {:leading 15}]]])
