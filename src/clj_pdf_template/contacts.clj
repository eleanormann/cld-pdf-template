(ns clj-pdf-template.contacts)

(defn contacts-cell
  [header-text]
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
