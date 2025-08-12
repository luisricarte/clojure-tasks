(ns task-crud.handler
  (:require
    [cheshire.core :as json]
    [ring.util.response :as response]
    [task-crud.db :as db]))


(defn create-task [task]
  (db/create-task task)
  (-> (response/response (json/generate-string {:status "Task received"}))
      (response/content-type "application/json")))