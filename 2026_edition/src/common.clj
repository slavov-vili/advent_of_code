(ns common
  (:require [clojure.string :as str]))

(defn read-input
  "Reads the lines of the specified input file into a list."
  [^String day]
  (let [filepath (format "src/%s/input.txt" day)]
    (str/split-lines (slurp filepath))))

; TODO: Add function to write output to day's directory
; TODO: Add functions solve1 and solve2 which take the day and a function to use to solve it
;       Both should read the input, apply the function, write the output and write it to output.txt
