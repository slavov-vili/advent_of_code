(ns day05.main
  (:require common)
  (:require [clojure.string :as str])
  (:require [clojure.set :as set]))

(def DAY "day05")

(def PATTERNS {
  :digit     #"\[(\d)\]"
  :multiply  #"\[\*(\d)\]"
  :divide    #"\[/(\d)\]"
  :replace   #"\[(\d)->(\d)\]"
  :octal     #"\[oct\]"
  :backspace #"\[bksp\]"
})

; FIXME: don't match twice
(defn parse-button
  "Parses a microwave button into a unary operator, which takes the current screen value as input."
  [button]
  (cond
    (re-matches (PATTERNS :digit) button)
    (fn [screen]
        (let [a (-> (re-matches (PATTERNS :digit) button)
                    (get 1))]
             (->> (str screen a)
                  (parse-long))))

    (re-matches (PATTERNS :multiply) button)
    (fn [screen]
        (let [a (-> (re-matches (PATTERNS :multiply) button)
                    (get 1)
                    (parse-long))]
        (* screen a)))

    (re-matches (PATTERNS :divide) button)
    (fn [screen]
        (let [a (-> (re-matches (PATTERNS :divide) button)
                    (get 1)
                    (parse-long))]
        (Math/floorDiv screen a)))

    (re-matches (PATTERNS :replace) button)
    (fn [screen]
        (let [m (re-matches (PATTERNS :replace) button),
              a (get m 1),
              b (get m 2)]
        (-> (str screen)
            (str/replace a b)
            (parse-long))))

    ; FIXME: use math instead
    (re-matches (PATTERNS :octal) button)
    (fn [screen]
        (parse-long (Long/toOctalString screen)))

    ; FIXME: use math instead
    (re-matches (PATTERNS :backspace) button)
    (fn [screen]
        (if (< screen 10)
            0
            (let [strScreen (str screen)]
                 (->> (dec (count strScreen))
                      (subs strScreen 0)
                      (parse-long)))))))

(defn parse-button-line
  "Parses a line of microwave buttons."
  [line]
  (->> (str/split line #" ")
       (map parse-button)))

(defn find-distinct-numbers
  "Finds all possible distinct numbers, reachable within n presses of the given buttons."
  ([buttons max_n] (find-distinct-numbers buttons 0 0 max_n))

  ([buttons screen n max_n]
   (if (>= n max_n)
       #{0}
       (->> buttons
            (map (fn [curButton]
                 (let [nextScreen (curButton screen),
                       nextN (inc n)]
                 (conj (find-distinct-numbers buttons nextScreen nextN max_n) nextScreen))))
            (reduce set/union #{})))))

(defn sum-reachable-numbers
  "Calculates the sum of all numbers reachable within n presses of the given buttons."
  [buttons max_n]
  (->> (find-distinct-numbers buttons max_n)
       (reduce +)))

(defn -main [& _args]
  (let [buttons (common/read-first-line-as DAY parse-button-line)]
    (common/solve1 DAY (fn [] (sum-reachable-numbers buttons 3)))))

