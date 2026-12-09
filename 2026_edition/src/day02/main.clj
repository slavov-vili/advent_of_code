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

(defn get-input
  "Gets the day's input and parses it."
  []
  (->> (common/read-first-line DAY)
    (map (comp keyword str)) ; NOTE: (keyword (str x))
    (cons START)))

(defn calc-distance
  "Calculates the distance between two waypoints."
  [[waypoint1, waypoint2]]
  (let [n (count WAYPOINTS),
        ordinal1 (WAYPOINTS waypoint1),
        ordinal2 (WAYPOINTS waypoint2)
        diff (- ordinal2 ordinal1)]
    ; (println (str "W1: " waypoint1 " (" (keyword waypoint1) ") = " ordinal1))
    ; (println (str "W2: " waypoint2 " (" (keyword waypoint2) ") = " ordinal2))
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

; Idea for part 2:
; 1. Map each waypoint in the program to its frequency
; 2. While there is stuff in the map: max dist += (frequency of furthest waypoint - 1) * 6
;   a. Make function which takes the current waypoint + a set of available ones and finds the one with the max distance
(defn -main [& _args]
  (let [program (get-input)]
    (common/solve1 DAY (fn [] (calc-program-distance program)))))
