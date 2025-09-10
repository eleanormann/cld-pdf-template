(ns clj-pdf-template.pdf.qr-test 
  (:require
   [clj-pdf-template.pdf.qr :as qr]
   [clojure.test :refer [deftest is]]
   [clj-http.client :as http]))

(deftest ^:integration generate-qr-test
  (let [url "https://www.google.com"]
   (qr/generate-qr url 300)
   (let [response (http/get url {:throw-exceptions false})]
      (is (= 200 (:status response)) (str "Expected 200, got " (:status response)))
      (is (re-find #"Google" (:body response)) "Response body did not contain 'Google'"))))