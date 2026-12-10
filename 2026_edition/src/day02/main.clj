(ns day02.main
  (:require common))

(def DAY "day02")

(def WAYPOINTS {
  :r 0,
  :o 1,
  :y 2,
  :g 3,
  :b 4,
  :v 5})

(def START :r)

(def MAX_WP_DIST (count WAYPOINTS))

(defn get-input
  "Gets the day's input and parses it."
  []
  (->> (common/read-first-line DAY)
    (map (comp keyword str)) ; NOTE: (keyword (str x))
    (cons START)))

(defn calc-distance
  "Calculates the distance between two waypoints."
  [[waypoint1, waypoint2]]
  (let [n MAX_WP_DIST,
        ordinal1 (WAYPOINTS waypoint1),
        ordinal2 (WAYPOINTS waypoint2)
        diff (- ordinal2 ordinal1)]
    (if (zero? diff)
        n
        (-> (+ diff n) ;Note: Technically clojure seems to be able to deal with negative modulos, but I ain't risking it.
            (mod n)))))

(defn calc-program-distance
  "Calculates the total distance travelled after processing a program."
  [program]
  (->> (partition 2 1 program)
       (map calc-distance)
       (reduce +)))

(defn calc-freq-reduce
  "Calculates how many steps between two waypoints should be skipped during optimization.

  Optimization is done based on waypoint frequency, meaning that if there are n instances
  of the next waypoint, we want to count (n-1) transitions between them.
  This breaks when the next waypoint is the same as the current one (can only happen at the
  start), because then the transition between the start and the next waypoint is counted twice."
  [currentWP, nextWP]
  (if (= currentWP nextWP)
    2
    1))

(defn find-furthest-wp
  "Finds the waypoint, which is furthest away from the current one."
  [currentWP, wps]
  (->> wps
    (map (fn [w] [w, (calc-distance [currentWP w])]))
    (sort-by second >)
    (first)))

(defn optimize-distance
  "Calculates the maximum possible distance after rearranging the waypoints of a program."
  [currentDist, currentWP, wpFrequencies]
  (if (empty? wpFrequencies)
    currentDist
    (let [[nextWP, distToNext] (->> (keys wpFrequencies)
                                (find-furthest-wp currentWP)),
          freq-reduce (calc-freq-reduce currentWP nextWP),
          nextDist (-> (wpFrequencies nextWP)
                    (- freq-reduce)
                    (* MAX_WP_DIST)
                    (+ distToNext)
                    (+ currentDist))
          nextFreqs (dissoc wpFrequencies nextWP)]
      (recur nextDist nextWP nextFreqs))))

(defn calc-max-distance
  "Just a helper function for triggering program optimization."
  [program]
  (->> (frequencies program)
    (optimize-distance 0 START)))

(defn -main [& _args]
  (let [program (get-input)]
    (common/solve1 DAY (fn [] (calc-program-distance program)))
    (common/solve2 DAY (fn [] (calc-max-distance program)))))
