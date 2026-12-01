(ns year2026.day1
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def input (slurp (io/resource "year2026day1.txt")))

(defn parse [input] (->> input
                         str/split-lines
                         (map parse-long)))

(defn solve-part-1 [input] (->> input
                                parse
                                frequencies
                                (sort-by last >)
                                (take 3)
                                (map first)
                                (apply *)))

(defn solve-part-2 [input] (->> input
                                parse
                                frequencies
                                (sort-by last)
                                (take 3)
                                (map first)
                                (apply *)))
(solve-part-1 input)
(solve-part-2 input)
