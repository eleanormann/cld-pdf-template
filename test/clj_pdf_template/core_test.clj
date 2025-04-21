(ns clj-pdf-template.core-test
  (:require [clojure.test :refer :all]
            [clj-pdf-template.core :as c]))

(deftest ^:integration a-test
  (testing "create pdf"
    (is (nil? (c/pdf-maker {:cover {:title (str "SAUSAGE-MAKERS ONLINE" "\n" "WHERE TO FIND")
                                    :subtitle "Listing of all Sausage making meet ups in Derbyshire(day order)"
                                    :logo-filename "frame.png"
                                    :qr-code-filename "frame.png"
                                    :qr-text "Scan the QR code to search online"
                                    :body-text nil}
                            :contacts {:header-text "List all your favorite people here and add their contact details so that you can call them"}
                            :notes (str "Notes\n"
                                        "O: Ordinary. This is the ordinary one. It is ordinary\n"
                                        "C: Crazy. Hot diggity, its crrrray-cray man!\n"
                                        "D: Don't. Just Don't.\n")}
                           )))))

(comment 
  {:title (str "SAUSAGE-MAKERS ONLINE" "\n" "WHERE TO FIND")
   :subtitle "Listing of all Sausage making meet ups in Derbyshire(day order)"
   :logo-filename "frame.png"
   :qr-code-filename "frame.png"
   :qr-text "Scan the QR code to search online"}
  
  [[:cell {:align :center :size 12}
    [:paragraph {:style :bold}]
    [:paragraph]
    [:spacer ]
    [:spacer {:leading 15}]]])
