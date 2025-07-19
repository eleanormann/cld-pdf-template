(ns clj-pdf-template.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.edn :as edn]
            [clj-pdf-template.pdf.pdf-maker :as pdf-maker]))

(deftest ^:integration a-test
  (testing "create pdf"
    (is (nil? (pdf-maker/generate-pdf (edn/read-string (slurp
                                             "/Users/eleanormann/Documents/WTF/confidential-content.edn"))
                           "/Users/eleanormann/Documents/WTF/pdf-maker-output.pdf")))))

