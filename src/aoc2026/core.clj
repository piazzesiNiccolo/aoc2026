(ns aoc2026.core
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn readFile
  "Read the input file"
  [file]
  (slurp (if (str/starts-with? file "/") file (io/resource file))))

(defn toLines
  "docstring"
  [blob]
  (str/split-lines blob))


(defn file-to-lines
  [path fn]
  (->> path
       readFile
       toLines
       (map fn)))

