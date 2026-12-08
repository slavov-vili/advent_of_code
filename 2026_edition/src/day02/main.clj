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

(defn calc-distance
  "Calculates the distance between two waypoints.

  Note: Technically clojure seems to be able to deal with negative modulos,
  but I ain't risking it"
  [waypoint1, waypoint2]
  (let [n (count WAYPOINTS),
        ordinal1 (get WAYPOINTS waypoint1),
        ordinal2 (get WAYPOINTS waypoint2)]
    (-> (- ordinal2 ordinal1)
      (+ n)
      ; FIXME: it has to be n+1, cos r->r = 6 steps?
      (mod (+ n 1)))))

; Idea:
; 1. Create map from each character in the sequence (as KEWORD) to a digit, starting at 0
; 2. Parse the input and map each digits do its num value
; 3. Iterate over them, using modulo math to figure out steps (subtract on both sides, then add n and then mod n)
(defn -main [& _args]
  (throw (ex-info "TODO: Implement me" {:type :failure})))
