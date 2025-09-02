(ns clj-pdf-template.pdf.pdf-maker-test
  (:require
   [clj-pdf-template.pdf.pdf-maker :as pdf-maker]
   [clojure.edn :as edn]
   [clojure.test :refer [deftest is testing]]))


(deftest ^:integration ^:pdf a-test
  (testing "create pdf with filename"
    (is (nil? (pdf-maker/generate-pdf (edn/read-string (slurp
                                                        "test/resources/test-confidential-content.edn"))
                                      "test/resources/pdf-maker-test-output.pdf")))))

(deftest ^:integration test-make-pdf-with-output-stream
  (testing "create pdf with filename"
    (is (bytes? (pdf-maker/generate-pdf-bytes
               (edn/read-string (slurp
                                 "test/resources/test-confidential-content.edn")))))))



