(ns year2026.day2
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def input (slurp (io/resource "year2026day2.txt")))
;; distance(char1, char2)
;; src = r
;; travelled = 0
;; for dst in program:
;;   travelled += distance(src, dst)
;;   src = dst
;;

(def start-char \r)
(def start-index 0)

(def indexes {\r 0
              \o 1
              \y 2
              \g 3
              \b 4
              \v 5})

(def preferences {\r [\r \v \b \g \y \o]
                  \o [\o \r \v \b \g \y]
                  \y [\y \o \r \v \b \g]
                  \g [\g \y \o \r \v \b]
                  \b [\b \g \y \o \r \v]
                  \v [\v \b \g \y \o \r]})

(defn distance [num1 num2]
  (let [diff (- num2 num1)]
    (if (<= diff 0)
      (+ diff 6)  ;; e.g. r->r or o->r
      diff)))

(defn solve-part-1 [input]
  (let [indexes (->> input
                     str/trim
                     seq
                     (map indexes))
        distances (map distance (conj indexes start-index) indexes)]

    (apply + distances)))

(solve-part-1 "obbvb\n")
(solve-part-1 "roygbv\n")
(solve-part-1 input)

(defn travel-far [current moves travelled]
  (let [new_current (some #(when (pos? (get moves % 0)) %) (preferences current))
        new_moves (merge moves {new_current (dec (moves new_current))})
        new_travelled (+ travelled (distance (indexes current) (indexes new_current)))]
    (if (every? #(= 0 %) (vals new_moves))
      new_travelled
      (do
        (prn new_current new_moves new_travelled)
        (recur new_current new_moves new_travelled)))))

(defn solve-part-2 [input]
  (let [moves (->> input
                   str/trim
                   seq
                   frequencies)]
    (travel-far \r moves 0)))

(solve-part-2 input)
