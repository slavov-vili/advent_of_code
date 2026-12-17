(ns common
  (:require [clojure.core :as core])
  (:require [clojure.java.io :as io])
  (:require [clojure.string :as str]))

; TODO: make this variadic
(defn +
  "Improves the + operator by supporting vectors."
  [value1 value2]
  (cond
    (-> (vector? value1)
        (and (vector? value2)))
    (if (-> (count value1)
            (= (count value2)))
        (for [i (range (count value1))]
          (+ (get value1 i) (get value2 i)))
        (throw (ex-info (format "Cannot add vectors of different lengths: %d and %d"
                          (count value1) (count value2))
          {:type :failure})))

    (-> (vector? value1)
        (and (number? value2)))
    (map (partial core/+ value2) value1)

    :else (core/+ value1 value2)))



(defn inc
  "Improves the inc function by supporting vectors."
  [value]
  (cond
    (vector? value)
    (let [increment (vec (map (fn [_] 1) value))]
      (+ value increment))

    :else (core/inc value)))



(defn min-vector
  "A helper method for doing vector minimum calculation."
  [value1 value2 i]
  (assert (or (vector? value1) (= nil value1)) "Value 1 must be a vector or nil!")
  (assert (or (vector? value2) (= nil value1)) "Value 2 must be a vector or nil!")
  (let [el1 (get value1 i),
        el2 (get value2 i),
        c (compare el1 el2)]
        (cond
          (= nil el2) value1
          (= nil el1) value2

          (< c 0) value1
          (> c 0) value2

          :else (min-vector value1 value2 (inc i)))))



(defn min
  "Improves the min function by supporting vectors."
  ([value] value)
  ([value1 value2]
    (cond
      (sequential? value1)
      (if (sequential? value2)
          (min-vector value1 value2 0)
          (throw (ex-info (format "Cannot find the min of a vector and a %s" (type value2)) {:type :failure})))
      :else (core/min value1 value2)))
  ([value1 value2 & more]
    (reduce min (min value1 value2) more)))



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

(defn read-first-line-as
  "Maps the first line of a day's input file using a given function."
  [day mapper]
  (mapper (read-first-line day)))

(defn read-lines-as
  "Maps the non-empty lines of the specified input file using a given function."
  [day mapper]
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
