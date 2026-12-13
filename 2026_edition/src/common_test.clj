(ns common-test
  (:require [common :as c])
  (:require [clojure.test :refer [run-tests deftest testing are]]))

(deftest +-operator-positive
  (testing "Vector sum"
    (are [expected vec1 vec2] (= expected (c/+ vec1 vec2))
      []   [] []
      [1]  [0] [1]
      [2]  [1] [1]
      [-1] [0] [-1]
      [1]  [2] [-1]
      [1 2] [0 1] [1 1]
      [3 5 7] [0 1 2] [3 4 5]))
  (testing "Vector and number sum"
    (are [expected v n] (= expected (c/+ v n))
      []   []   1
      [1]  [0]  1
      [2]  [1]  1
      [-1] [0] -1
      [1]  [2] -1))
  (testing "Number sum"
    (are [expected num1 num2] (= expected (c/+ num1 num2))
      0  0  0
      1  0  1
      2  1  1
      -1 0 -1
      1  2 -1)))

; TODO: test different lengths
(deftest min-positive
  (testing "Vector min"
    (are [expected vec1 vec2] (= expected (c/min vec1 vec2))
      []    []    []
      [0]   [0]   [1]
      [1]   [1]   [2]
      [1]   [2]   [1]
      [-1]  [-1]  [0]
      [0 1] [0 1] [0 1]
      [0 1] [0 1] [1 1]
      [0 0] [0 1] [0 0]
      [0 1] [0 1] [0 2]
      [0 1 2] [0 1 2] [0 1 3]))
  (testing "Number min"
    (are [expected num1 num2] (= expected (c/min num1 num2))
      0  0  0
      0  0  1
      1  1  2
      -1 0 -1)))

(run-tests)
