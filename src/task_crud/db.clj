(ns task-crud.db
(:require [next.jdbc :as jdbc]
          [next.jdbc.sql :as sql]
          [cheshire.core :as json]))

(def db-spec {:dbtype "postgresql"
               :dbname "crud-clojure"
               :host "localhost"
               :port 5432
               :user "postgres"
               :password "root"})

(def ds (jdbc/get-datasource db-spec))



(defn get-task []
  (jdbc/execute! ds ["SELECT * FROM task"]))


(defn get-taskById [id]
  (jdbc/execute! ds ["SELECT * FROM task WHERE id = ?" (Integer/parseInt id)]))


(defn create-task [task]
  (jdbc/execute! ds ["INSERT INTO task (title, description, status, user_id) VALUES (?, ?, ?, ?)"
      (:title task) (:description task) (:status task) (:user_id task)]))