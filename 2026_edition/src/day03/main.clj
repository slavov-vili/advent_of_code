(ns day03.main
  (:require common)
  (:require [common.grid :as g]))

(def DAY "day03")

(def TREE \#)

(defn is-tree
  "Checks if a given position of the grid is a tree."
  [pos grid]
  (let [res (= TREE (get-in grid pos))]
    ; (printf "%s[%s] is a tree: %s\n" (get-in grid pos) pos, res)
    res))

(defn count-trees
  "Counts the numbers of trees in the grid."
  [grid]
  (->> (g/get-positions grid)
    (filter (fn [pos] (is-tree pos grid)))
    (count)))

(defn is-square
  "Checks whether the two positions in the grid form a square."
  [[topLeft botRight] grid]
  ; (printf "Corners: %s, %s\n" (vec topLeft) (vec botRight))
  (let [[tlRow tlCol] topLeft,
        [brRow brCol] botRight,
        topRight [(min tlRow brRow) (max tlCol brCol)],
        botLeft  [(max tlRow brRow) (min tlCol brCol)]]
    (-> (is-tree topLeft grid)
        (and (is-tree botRight grid))
        (and (is-tree topRight grid))
        (and (is-tree botLeft  grid)))))

(defn count-squares
  "Counts the number of squares with a given top left corner in the grid."
  ([grid] (->> (g/get-positions grid)
            (map (fn [pos] (count-squares pos grid)))
            (reduce +)))
  ([topLeft grid]
    (->> (for [i (range),
                :let [botRight (common/+ topLeft [(inc i) (inc i)])]
                :while (g/valid-pos? botRight grid)]
            [topLeft botRight])
         (filter (fn [c] (is-square c grid)))
         (count))))

(defn -main [& _args]
  (let [grid (common/read-grid DAY)]
    (common/solve1 DAY (fn [] (count-squares grid)))))
