(ns aoc2026.days
  (:require
   [aoc2026.core :as core]
   [clojure.string :as str]))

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

(defn readDirection [distances state ch]
  {:total (+ (get state :total) (+ (str/index-of (get distances (get state :current)) ch) 1)) :current (keyword (str ch))})

(defn path [st distances] (reduce (partial readDirection distances) {:total 0 :current :r} st))


(defn day2part1-str [str]
  (->>
   {:r "oygbvr" :o "ygbvro" :y "gbvroy" :g "bvroyg" :b "vroygb" :v "roygbv"}
   (path str)
   ((core/flip get) :total)))


(defn day2part1 [path] (day2part1-str (core/readFile path)))