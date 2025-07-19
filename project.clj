(defproject clj-pdf-template "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [clj-pdf "2.7.0"]
                 [clojure.java-time "1.4.3"]
                 [org.clojure/java.jdbc "0.7.12"]
                 [org.postgresql/postgresql "42.7.5"]
                 [migratus "1.6.4"]
                 [metosin/reitit "0.9.1"]
                 [metosin/muuntaja "0.6.11"]
                 [ring/ring-core "1.10.0"]
                 [ring/ring-jetty-adapter "1.10.0"]
]
  :main ^:skip-aot clj-pdf-template.core
  :repl-options {:init-ns clj-pdf-template.core})
