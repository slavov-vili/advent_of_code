(ns day01.main
  (:require common))

(def day "day01")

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
  (let [ids (common/read-longs day)]
    (common/solve day 1 (fn [] (print-three ids >)))
    (common/solve day 2 (fn [] (print-three ids <)))))
