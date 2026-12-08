(ns common
  (:require [clojure.java.io :as io])
  (:require [clojure.string :as str]))

(defn solve
  "Solves the given puzzle, prints its output and saves it in the output file."
  [day, part, solver]
  (let [output (format "Part %d: %s" part (solver))
        append? (case part
                  1 false
                  2 true
                  nil)]
    (case append?
      nil (throw (ex-info (str "Invalid part: " part) {:type :failure}))
      (do
        (println output)
        (with-open [w (io/writer (format "src/%s/output.txt" day) :append append?)]
          (.write w (str output "\n")))))))

(defn read-lines
  "Reads the lines of the specified input file into a list."
  [day]
  (let [filepath (format "src/%s/input.txt" day)]
    (str/split-lines (slurp filepath))))

(defn read-lines-as
  "Maps the non-empty lines of the specified input file using a given function."
  [day, mapper]
  (->> (read-lines day)
    (remove str/blank?)
    (map mapper)))

(defn read-longs
  "Parses the lines of the specified input file into a list of longs."
  [day]
  (read-lines-as day parse-long))
