(ns clj-pdf-template.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.edn :as edn]
            [clj-pdf-template.pdf.pdf-maker :as pdf-maker]))

(deftest ^:integration a-test
  (testing "create pdf with filename"
    (is (nil? (pdf-maker/generate-pdf (edn/read-string (slurp
                                                        "/Users/eleanormann/Documents/WTF/confidential-content.edn"))
                                      "/Users/eleanormann/Documents/WTF/pdf-maker-output.pdf")))))

(deftest ^:integration test-make-pdf-with-output-stream
  (testing "create pdf with filename"
    (is (bytes? (pdf-maker/generate-pdf-bytes
               (edn/read-string (slurp
                                 "/Users/eleanormann/Documents/WTF/confidential-content.edn")))))))



