(ns clj-pdf-template.api.ai-test
  (:require
   [clj-pdf-template.api.ai :as ai]
   [clj-pdf-template.pdf.db :as db]
   [clojure.data.json :as json]
   [clojure.test :refer [deftest is]]
   [clj-pdf-template.pdf.db-test :as db-test]))


(deftest ^:integration ^:api extract-ai-message-test
  (with-redefs [db/db db-test/db-test](is (= {"meeting_day" "Friday", "meeting_time" "7.30-9.00pm", "location_name" "MATLOCK"}
          (-> (ai/ai-handler {:body-params {:message "matlock on friday at 7"}})
              :body
              json/read-str
              first
              (select-keys ["meeting_day" "meeting_time" "location_name"]))))))

(comment
  "example groq response"
  {:cached nil, :request-time 543, :repeatable? false, :protocol-version {:name "HTTP", :major 1, :minor 1}, :streaming? true, :chunked? true, :cookies {"__cf_bm" {:discard false, :domain "groq.com", :path "/", :secure true, :value "uLZDluhQxBloIer9Ucn3XTcVnLhmp3H2qgXxu4GJGeA-1753377556-1.0.1.1-2hkGtG41ICSeb68b0n7e59gWwVeN8a9RSOOeAJE5DKkr_73y3gFd7vwFUVzer4Km5BVhAmbLYfTTK8wwIxq1hzQeRa1L3XFLQupTs4XwT6Q", :version 0}}, :reason-phrase "OK", :headers {"x-ratelimit-reset-requests" "1m26.4s", "Server" "cloudflare", "via" "1.1 google", "x-groq-region" "fra", "Content-Type" "application/json", "alt-svc" "h3=\":443\"; ma=86400", "x-ratelimit-remaining-tokens" "11862", "Connection" "close", "x-ratelimit-reset-tokens" "690ms", "x-ratelimit-limit-requests" "1000", "Transfer-Encoding" "chunked", "cf-cache-status" "DYNAMIC", "CF-RAY" "964514dd3dbc9a08-LHR", "Date" "Thu, 24 Jul 2025 17:19:16 GMT", "vary" "Origin", "x-request-id" "req_01k0yq4hjkevxvpynkhee4r1ms", "x-ratelimit-remaining-requests" "999", "Cache-Control" "private, max-age=0, no-store, no-cache, must-revalidate", "x-ratelimit-limit-tokens" "12000"}, :orig-content-encoding "gzip", :status 200, :length -1, :body "{\"id\":\"chatcmpl-57385435-887b-4b2b-a8eb-5b3149563ff0\",\"object\":\"chat.completion\",\"created\":1753377556,\"model\":\"llama-3.3-70b-versatile\",\"choices\":[{\"index\":0,\"message\":{\"role\":\"assistant\",\"content\":\"{\\\"meeting_day\\\": \\\"Friday\\\", \\\"meeting_time\\\": null, \\\"location_name\\\": \\\"SAWMILLS\\\"}\"},\"logprobs\":null,\"finish_reason\":\"stop\"}],\"usage\":{\"queue_time\":0.09512851,\"prompt_tokens\":187,\"prompt_time\":0.009495678,\"completion_tokens\":23,\"completion_time\":0.061714184,\"total_tokens\":210,\"total_time\":0.071209862},\"usage_breakdown\":null,\"system_fingerprint\":\"fp_3f3b593e33\",\"x_groq\":{\"id\":\"req_01k0yq4hjkevxvpynkhee4r1ms\"},\"service_tier\":\"on_demand\"}\n", :trace-redirects []}

  )