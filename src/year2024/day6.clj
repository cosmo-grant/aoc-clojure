(ns year2024.day6
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def example-part-1 "....#.....
.........#
..........
..#.......
.......#..
..........
.#..^.....
........#.
#.........
......#...")

(def guard-icons #{\> \< \v \^})

;; data structures:
;;   grid: seq of strings, grid[i][j] is line i, char j
;;   positions hash-set of coordinates, where the guard has been, including initial
;;
;; functions:
;;   step: grid -> grid, advance guard one step, needs to change guard char between ^, >, v, <
;;   patrol: step(grid) until guard goes off grid, adding location at each step (for)

(defn parse [input] (str/split-lines input))

(defn get-char [grid row col] (get (get grid row) col))

(defn set-char [grid row col char] (let [target (get grid row)]
                                     (vec (concat (take row grid)
                                                  [(str (apply str (take col target)) char (apply str (drop (inc col) target)))]
                                                  (drop (inc row) grid)))))

(defn guard-state [grid] (let [max-row (count grid)
                               max-col (count (get grid 0))]
                           (take 1 (for [row (range max-row) col (range max-col) :when (contains? guard-icons (get-char grid row col))] {:row row :col col :icon (get-char grid row col)}))))

(defn guard-coords [grid] (let [{row :row col :col} (guard-state grid)] [row col]))

(defn guard-exiting? [grid] (let [{row :row col :col icon :icon} (guard-state grid)
                                  max-row (dec (count grid))
                                  max-col (dec (count (get grid 0)))]
                              (or
                               (and (= row 0) (= icon \^))  ;; fall off top
                               (and (= row max-row) (= icon \v))  ;; fall off bottom
                               (and (= col max-col) (= icon \>))  ;; fall off right
                               (and (= col 0) (= icon \<)))))  ;; fall off left

(defn step
  "Assumes the guard is not exiting."
  [grid] (let [{row :row col :col icon :icon} (guard-state grid)]
           (cond
             (and (= icon \>) (= \# (get-char grid row (inc col)))) (set-char grid row col \v) ;; right, obstacle
             (and (= icon \>) (not (= \# (get-char grid row (inc col))))) (set-char (set-char grid row col ".") row (inc col) \>)  ;; right, no obstacle

             (and (= icon \v) (= \# (get-char grid (inc row) col))) (set-char grid row col \<) ;; down, obstacle
             (and (= icon \v) (not (= \# (get-char grid (inc row) col)))) (set-char (set-char grid row col ".") (inc row) col \v)  ;; down, no obstacle

             (and (= icon \<) (= \# (get-char grid row (dec col)))) (set-char grid row col \^) ;; left, obstacle
             (and (= icon \<) (not (= \# (get-char grid row (dec col))))) (set-char (set-char grid row col ".") row (dec col) \<)  ;; left, no obstacle

             (and (= icon \^) (= \# (get-char grid (dec row) col))) (set-char grid row col \>) ;; up, obstacle
             (and (= icon \^) (not (= \# (get-char grid (dec row) col)))) (set-char (set-char grid row col ".") (dec row) col \^)))) ;; up, no obstacle

(defn patrol [starting-grid] (loop [grid starting-grid
                                    positions #{}]
                               (if (guard-exiting? grid)
                                 (conj positions (guard-coords grid))
                                 (recur (step grid)
                                        (conj positions (guard-coords grid))))))

(defn solve-part-1 [input] (->> input
                                parse
                                patrol
                                count))
(solve-part-1 example-part-1)
(solve-part-1 (slurp (io/resource "6.txt")))

