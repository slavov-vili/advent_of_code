(ns day04.main
  (:require common))

(def DAY "day04")

(def WILDCARD \?)

(defn generate-bucket
  "Generates a bucket of characters given an index and bucket count."
  [barcode bucketIndex bucketCount]
  (let [barcodeSize (count barcode),
        res (->> (for [i (range barcodeSize)
             :let [valueIndex (+ bucketIndex (* i bucketCount))]
             :while (< valueIndex barcodeSize)]
            valueIndex)
       (map (partial get barcode))
       (remove (partial = WILDCARD))
       (set))]
    ; (printf "Bucket %d/%d of %s: %s\n" bucketIndex bucketCount barcode (vec res))
    res))

(defn calc-min-instructions
  "Calculates the minimum number of instructions required to produce a barcode."
  [barcode bucketCount]
  (as-> (range bucketCount) x
       (map (fn [bucketIndex] (generate-bucket barcode bucketIndex bucketCount)) x)
       (filter (fn [b] (> (count b) 1)) x)
       (count x)
       (if (= x 0)
           bucketCount
          (calc-min-instructions barcode (inc bucketCount)))))

(defn sum-min-instructions
  "Sums the minimum instructions required to generate each barcode."
  [barcodes]
  (->> barcodes
    (map (fn [b] (do
      (let [res (calc-min-instructions b 1)]
        ; (printf "Min instructions for %s is: %d\n" b res)
        res))))
    (reduce +)))

(defn -main [& _args]
  (let [barcodes (common/read-lines DAY)]
    (common/solve1 DAY (fn [] (sum-min-instructions barcodes)))))
