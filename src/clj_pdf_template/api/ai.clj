(ns clj-pdf-template.api.ai
  (:require
   [clj-http.client :as client]
   [clojure.data.json :as json]
   [clojure.pprint :refer [pprint]]
   [clj-pdf-template.pdf.db :as db]))

;;externalise this
(defn groq-request [user-input]
  {:url "https://api.groq.com/openai/v1/chat/completions"
   :api-key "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"
   :body {"model" "llama-3.3-70b-versatile",
          "messages" [{"role" "user",
                       "content" (str "Can you extract some json values for my map of \"meeting_time\" ,\"meeting_day\", \"location_name\"? Here's an example from the string \"Sawmills village hall, sawmills, Thursday evening meeting at 6-7\" {\"meeting_day\": \"Thursday\", \"meeting_time\": \"6.00-7.00pm\", \"location_name\": \"SAWMILLS\"}."
                                      "Please only include the json map in your response"
                                      "location_name is a town or village name. If you think it might be a misspelling of one of these towns, please correct it [DERBY, ASHBOURNE, BURTON, BELPER, ASHBY-DE-LA-ZOUCH]"
                                      "Time formating: Only provide a meeting_time value if there is enough input info to create the string HH.mm-HH.mm[am|pm]. do not guess the time, but if am pm is not included
                                       infer am if between 9 and 11 inclusive, otherwise pm. A single time is not sufficient information to infer meeting_time so meeting_time should be null, e.g. \"sawmills at 7\" would be  {\"location_name\" : \"SAWMILLS\", \"meeting_time\" : null} . Input: " 
                                      user-input)}]}})

(defn extract-ai-message [ai-response]
  (prn (json/read-str (:body ai-response)))
  (-> ai-response
      :body
      json/read-json
      :choices
      first
      :message :content
      json/read-str))


(defn create-meeting-response [ai-response]
  (let  [ai-derived-json-map (extract-ai-message ai-response)
         _ (prn "printing" ai-derived-json-map)
        

         meeting (if (empty? (vals ai-derived-json-map))
                   ai-derived-json-map
                   (db/single-meeting-details db/db ai-derived-json-map))]
    {:status 200
     :headers {"Content-Type" "application/json"}
     :body (json/write-str meeting)}))

(defn ai-handler [{{:keys [message]} :body-params}]
  (prn "Requesting groq for data formating of: " message)
  (let [{:keys [url api-key body]} (groq-request message)
        response (client/post url
                              {:headers {"Content-Type" "application/json; charset=UTF-8"
                                         "Authorization" (str "Bearer " api-key)}
                               :body (json/write-str body)
                               :throw-exceptions false})]

    (if (= 200 (:status response))
      (create-meeting-response response)
      response)
    
    ))
