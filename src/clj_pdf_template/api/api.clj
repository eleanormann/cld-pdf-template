(ns clj-pdf-template.api.api
  (:require
   [clj-pdf-template.api.ai :as ai]
   [clj-pdf.core :as clj-pdf]
   [clj-pdf-template.pdf.pdf-maker :as pdf]
   [clj-pdf-template.utils :as utils]
   [clojure.edn :as edn]
   [clojure.spec.alpha]
   [clojure.tools.logging :as log]
   [muuntaja.core :as m]
   [muuntaja.format.edn :as mf.edn]
   [reitit.ring :as ring]
   [reitit.ring.middleware.muuntaja :as muuntaja]
   [ring.middleware.cors :refer [wrap-cors]]
   [ring.util.response :as response]) 
  (:import
   [org.apache.commons.io.output ByteArrayOutputStream]))


(def muuntaja-instance (m/create (assoc-in m/default-options
                                           [:formats "application/edn"]
                                           mf.edn/format)))

(defn generate-pdf-handler [{:keys [body-params]}]
  (let [pdf-bytes (pdf/generate-pdf-bytes body-params)
        output-filename (str "wtf-" (utils/date->release-date "-") ".pdf")]
    (-> (response/response pdf-bytes)
        (response/content-type "application/pdf")
        (response/header "Content-Disposition" 
                         (str "filename=\" attachment; \"" output-filename "\"")))))

(defn generate-pdf-handler-test [req]
  (let [raw-body (slurp (:body req))
        parsed (edn/read-string raw-body)]
    (log/info (:body req) "Manually parsed EDN:" parsed)
    {:status 200 :body "ok"}))

(defn echo-handler [req]
  (let [body (-> req :body slurp edn/read-string)]
    (println "BODY:" body)
    {:status 200
     :headers {"Content-Type" "application/json"}
     :body body}))



(defn predefined-pdf-request-handler [_req]
  (let [confidential-content (edn/read-string (slurp (System/getenv "CONFIDENTIAL_CONTENT")))
        pdf-bytes (pdf/generate-pdf-bytes confidential-content)]
    (-> (response/response pdf-bytes)
        (response/header "Content-Type" "application/pdf")
        (response/header "Content-Disposition" "inline; filename=\"example.pdf\""))))

(def app
  (-> (ring/ring-handler
       (ring/router
        [["/api/pdf"
          {:post {:handler generate-pdf-handler}
           :get {:handler predefined-pdf-request-handler}}]
         ["/api/ai"
          {:options (fn [_] {:status 200})
           :post {:handler ai/ai-handler}}]]
        {:data {:muuntaja muuntaja-instance
                :middleware [muuntaja/format-middleware]
                }})
       (ring/create-default-handler)
       )
      (wrap-cors
       :access-control-allow-origin [#"http://localhost:5173" #"https://eleanormann.github.io"]
       :access-control-allow-methods [:get :post :options :delete :put]
       :access-control-allow-headers ["Content-Type" :authorization :accept "Origin"])))


