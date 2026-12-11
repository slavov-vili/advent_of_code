(ns common
  (:require [clojure.core :as c])
  (:require [clojure.java.io :as io])
  (:require [clojure.string :as str]))

(defn +
  "Improves the + operator by supporting vectors."
  [value1 value2]
  (if (-> (vector? value1)
          (and (vector? value2)))
      (if (-> (count value1)
              (= (count value2)))
          (for [i (range (count value1))]
            (+ (get i value1) (get i value2)))
          (throw (ex-info (format "Cannot add vectors of different lengths: %d and %d"
                            (count value1) (count value2))
            {:type :failure})))
      (if (-> (vector? value1)
              (and (number? value2)))
          (map (partial c/+ value2) value1)
          ; FIXME: NPE
          (c/+ value1 value2))))

(defn inc
  "Improves the inc function by supporting vectors."
  [value]
  (let [increment (vec (map (fn [_] 1) value)),
        res (if (vector? value)
            (+ value increment)
            (c/inc value))]
    (printf "inc %s = %s\n" value (vec res)) res))



(defn solve
  "Solves the given puzzle, prints its output and saves it in the output file."
  [day, part, solver]
  (let [output (format "%s: %s" (name part) (solver))
        append? (case part
                  :Part_1 false
                  :Part_2 true
                  nil)]
    (case append?
      nil (throw (ex-info (format "Invalid part: %s" (name part)) {:type :failure}))
      (do
        (println output)
        (with-open [w (io/writer (format "src/%s/output.txt" day) :append append?)]
          (.write w (str output "\n")))))))

(defn solve1
  "Solves part 1 of a given day."
  [day, solver]
  (solve day :Part_1 solver))

(defn solve2
  "Solves part 2 of a given day."
  [day, solver]
  (solve day :Part_2 solver))



(defn read-lines
  "Reads the lines of a day's input file into a list."
  [day]
  (let [filepath (format "src/%s/input.txt" day)]
    (str/split-lines (slurp filepath))))

(defn read-first-line
  "Reads the first line of a day's input file."
  [day]
  (-> (read-lines day)
    (get 0)))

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

(defn read-grid
  "Parses the lines of the specified input file int a 2d grid."
  [day]
  (-> day
    (read-lines-as vec)
    (vec)))
