(ns clj-pdf-template.core-test
  (:require [clojure.test :refer :all]
            [clj-pdf-template.core :as c]
            [clojure.edn :as edn]))

(deftest ^:integration a-test
  (testing "create pdf"
    (is (nil? (c/pdf-maker (edn/read-string (slurp
                                             "/Users/eleanormann/Documents/WTF/confidential-content.edn"))
                           "/Users/eleanormann/Documents/WTF/pdf-maker-output.pdf")))))

