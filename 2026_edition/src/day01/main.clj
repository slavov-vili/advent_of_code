(ns day01.main
  (:require [clojure.string :as str])
  (:require common))

(defn print-three
  "Prints the result of multiplying the first 3 values after sorting the sequence
   by frequency using the given comparator."
  [^clojure.lang.IPersistentMap ids, ^Integer part, ^java.util.Comparator comp]
  (->> (frequencies ids)
       (sort-by val comp)
       (take 3)
       (map key)
       (reduce *)
       (printf "Part %d: %d\n" part)))

(defn -main [& _args]
  (let [ids (map parse-long (filter (complement str/blank?) (common/read-input "day01")))]
  (print-three ids 1 >)
  (print-three ids 2 <)))
