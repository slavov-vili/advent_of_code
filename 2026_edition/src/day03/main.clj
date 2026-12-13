(ns day03.main
  (:require common)
  (:require [common.grid :as g]))

(def DAY "day03")

(def TREE \#)

(defn is-tree?
  "Checks if a given position of the grid is a tree."
  [grid pos]
  (let [res (= TREE (get-in grid pos))]
    res))

(defn is-square?
  "Checks whether the two positions in the grid form a square."
  [grid [topLeft botRight]]
  (let [[tlRow tlCol] topLeft,
        [brRow brCol] botRight,
        topRight [(min tlRow brRow) (max tlCol brCol)],
        botLeft  [(max tlRow brRow) (min tlCol brCol)]]
    (-> (is-tree? grid topLeft)
        (and (is-tree? grid botRight))
        (and (is-tree? grid topRight))
        (and (is-tree? grid botLeft)))))

(defn count-squares
  "Counts the number of squares with a given top left corner in the grid."
  ([grid] (->> (g/get-positions-where grid (partial is-tree? grid))
            (map (partial count-squares grid))
            (reduce +)))
  ([grid topLeft]
    (->> (for [i (range),
                :let [botRight (common/+ topLeft (inc i))]
                :while (g/valid-pos? grid botRight)]
            [topLeft botRight])
         (filter (partial is-square? grid))
         (count))))

(defn is-bot-right?
  "Checks if the given target position is bottom right of the given source position."
  [src tar]
  (let [res (-> (> (g/get-row tar) (g/get-row src))
      (or (> (g/get-col tar) (g/get-col src))))]
    res))

(defn is-square2?
  "Checks whether the two positions in the grid form a square, regardless of orientation."
  [grid [topLeft botRight]]
  (let [res (let [[tlRow tlCol] topLeft,
        [brRow brCol] botRight,
        dRow (- brRow tlRow),
        dCol (- brCol tlCol),
        topRight [
          (/ (+ tlRow brRow (- dCol)) 2)
          (/ (+ tlCol brCol dRow) 2)],
        botLeft [
          (/ (+ tlRow brRow dCol) 2)
          (/ (+ tlCol brCol (- dRow)) 2)],
        isNew (= topLeft (common/min topLeft topRight botLeft botRight))]
    (if isNew
      (-> (is-tree? grid topLeft)
          (and (is-tree? grid botRight))
          (and (is-tree? grid topRight))
          (and (is-tree? grid botLeft )))
      false))]
    res))

(defn count-all-squares
  "Counts all squares with a given top left corner in the grid, regardless of orientation."
  ([grid] (->> (g/get-positions-where grid (partial is-tree? grid))
            (map (partial count-all-squares grid))
            (reduce +)))
  ([grid topLeft]
    (->> (g/get-positions-where grid (partial is-tree? grid))
         (filter (partial is-bot-right? topLeft))
         (map (partial vector topLeft))
         (filter (partial is-square2? grid))
         (count))))

(defn -main [& _args]
  (let [grid (common/read-grid DAY)]
    (common/solve1 DAY (fn [] (count-squares grid)))
    (common/solve2 DAY (fn [] (count-all-squares grid)))))
