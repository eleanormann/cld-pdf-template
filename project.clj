(defproject clj-pdf-template "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [clj-pdf "2.7.0"]
                 [clojure.java-time "1.4.3"]
                 [org.clojure/java.jdbc "0.7.12"] ;;TODO remove
                 [org.postgresql/postgresql "42.7.5"]
                 [migratus "1.6.4"]
                 [metosin/reitit "0.9.1"]
                 [metosin/muuntaja "0.6.11"]
                 [ring/ring-core "1.10.0"]
                 [ring/ring-jetty-adapter "1.10.0"]
                 [org.clojure/tools.logging "1.2.4"]
                 [ch.qos.logback/logback-classic "1.4.14"]
                 [org.clojure/data.json "2.5.0"]
                 [clj-http "3.12.3"]
                 [ring-cors "0.1.13"]
                 [ring/ring-devel "1.11.0"]
                 [hikari-cp "3.3.0"]
                 [com.github.seancorfield/next.jdbc "1.3.1048"]
                 [com.h2database/h2 "2.2.224"]
                 [mount/mount "0.1.16"]
                 [com.google.zxing/core "3.5.1"]
                 [com.google.zxing/javase "3.5.1"]
                 ]
  
  :profiles {:dev {:plugins [[lein-dotenv "RELEASE"]]}
             :test {:test-selectors {:default (complement :integration)
                                     :integration :integration
                                     :api :api
                                     :pdf :pdf}}}
  :main ^:skip-aot clj-pdf-template.core
  :repl-options {:init-ns clj-pdf-template.core})
