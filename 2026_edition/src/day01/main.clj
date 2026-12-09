(ns day01.main
  (:require common))

(def DAY "day01")

(defn print-three
  "Prints the result of multiplying the first 3 values after sorting the sequence
   by frequency using the given comparator."
  [ids, comp]
  (->> (frequencies ids)
       (sort-by val comp)
       (take 3)
       (map key)
       (reduce *)))

(defn -main [& _args]
  (let [ids (common/read-longs DAY)]
    (common/solve1 DAY (fn [] (print-three ids >)))
    (common/solve2 DAY (fn [] (print-three ids <)))))
