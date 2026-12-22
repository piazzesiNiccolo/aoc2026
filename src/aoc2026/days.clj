(ns aoc2026.days
  (:require
   [aoc2026.core :as core]))

(defn day1-part
  [file cmp]
  (->>
   (core/file-to-lines file parse-long)
   (frequencies)
   (sort-by val cmp)
   (take 3)
   (keys)
   (reduce  * 1)))

(defn day1-part1
  [file]
  (day1-part file >))

(defn day1-part2
  [file]
  (day1-part file <))