(ns task-crud.server
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [compojure.core :refer [defroutes GET POST PUT DELETE]]
            [compojure.route :as route]
            [ring.util.response :as response]
            [cheshire.core :as json]
            [task-crud.db :as db]
            [clojure.java.io :as io]
            [task-crud.middleware :as middleware]
            [task-crud.handler :as handler]))



(defroutes app-routes
  (GET "/" [] (response/response "Task CRUD API is running!"))
  ; Get all tasks
  (GET "/tasks" [] (-> (response/response (json/encode (db/get-task)))
                       (response/content-type "application/json")))
  ; Get tasks by ID
  (GET "/task/:id" [id] (-> (response/response (json/encode (db/get-taskById id)))
                       (response/content-type "application/json")))
  ; Create a new task
  (POST "/task" req (handler/create-task (:body req)))
  ;Not found
  (route/not-found "404 - Not Found"))


(defn -main []
  (println "Servidor rodando em http://localhost:3000")
  (run-jetty (middleware/wrap-json-body app-routes) {:port 3000}))


; GET TASKS BY ID
; GET TASKS
; POST TASKS
; PUT TASKS
; DELETE TASKS

; GET USERS BY ID
; GET USERS
; POST USERS
; PUT USERS
; DELETE USERS