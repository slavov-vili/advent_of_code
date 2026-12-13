(ns common.grid)

(defn get-row
  "Gets the row of a given position."
  [pos]
  (first pos))

(defn get-col
  "Gets the column of a given position."
  [pos]
  (second pos))

(defn get-dimensions
  "Returns the dimensions of a grid."
  [grid]
  [(count grid) (count (get grid 0))])

(defn get-positions
  "Returns all positions of a grid in an iteration order."
  [grid]
    (let [pos (if (-> (empty? grid)
            (or (empty? (get grid 0))))
        []
        (let [[height width] (get-dimensions grid)]
          (for [row (range height),
                col (range width)]
            [row, col])))]
     pos))

(defn get-positions-where
  "Returns all positions of a grid, which match the given predicate."
  [grid, pred]
  (->> (get-positions grid)
       (filter pred)))

(defn valid-pos?
  "Checks whether the given position is valid for the given grid."
  [grid pos]
  (let [[row col] pos,
        [height width] (get-dimensions grid)]
    (-> (>= row 0)
        (and (>= col 0))
        (and (<= row height))
        (and (<= col width)))))

