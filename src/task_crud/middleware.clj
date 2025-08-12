(ns task-crud.middleware
  (:require
    [cheshire.core :as json]
    [clojure.java.io :as io]))

(defn wrap-json-body [handler]
  (fn [request]
    (let [body-str (slurp (io/reader (:body request)))
          json-map (json/parse-string body-str true) 
          new-req  (assoc request :body json-map)]
      (handler new-req))))