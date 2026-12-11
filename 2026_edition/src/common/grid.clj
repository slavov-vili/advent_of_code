(ns common.grid)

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
    (printf "Positions of %s:\n%s\n" grid pos) pos))

(defn valid-pos?
  "Checks whether the given position is valid for the given grid."
  [pos grid]
  (let [[row col] pos,
        [height width] (get-dimensions grid)]
    (-> (>= row 0)
        (and (>= col 0))
        (and (<= row height))
        (and (<= col width)))))

