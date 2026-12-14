(ns day04.main
  (:require common))

(def DAY "day04")

(def WILDCARD \?)

(defn fix-barcode
  "Fixes the barcode by removing all newlines."
  [barcodes]
  (reduce str barcodes))

(defn generate-bucket
  "Generates a bucket of characters given an index and bucket count."
  [barcode bucketIndex bucketCount]
  (let [barcodeSize (count barcode)]
       (->> (for [i (range barcodeSize)
                  :let [valueIndex (+ bucketIndex (* i bucketCount))]
                  :while (< valueIndex barcodeSize)]
                valueIndex)
       (map (partial get barcode))
       (remove (partial = WILDCARD))
       (set))))

(defn calc-min-instructions
  "Calculates the minimum number of instructions required to produce a barcode."
  ([barcode] (calc-min-instructions barcode 1))

  ([barcode bucketCount]
  (as-> (range bucketCount) x
       (map (fn [bucketIndex] (generate-bucket barcode bucketIndex bucketCount)) x)
       (filter (fn [b] (> (count b) 1)) x)
       (count x)
       (if (= x 0)
           bucketCount
          (calc-min-instructions barcode (inc bucketCount))))))

(defn sum-min-instructions
  "Sums the minimum instructions required to generate each barcode."
  [barcodes]
  (->> barcodes
    (map (fn [b] (calc-min-instructions b)
        ; (printf "Min instructions for %s is: %d\n" b res)
        ))
    (reduce +)))

(defn -main [& _args]
  (let [barcodes (common/read-lines DAY)]
    (common/solve1 DAY (fn [] (sum-min-instructions barcodes)))
    (common/solve2 DAY (fn [] (calc-min-instructions (fix-barcode barcodes))))))
