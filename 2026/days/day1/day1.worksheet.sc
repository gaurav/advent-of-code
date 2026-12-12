/*
 * DAY 1
 *
 * Problem: https://adventofcode.com/2026/day/1
 */

import java.nio.file.Path
import java.io.File
import scala.io.Source
import scala.util.Using

val HOME_DIR = System.getProperty("user.home")
val ROOT_DIR = Path.of(HOME_DIR, "code/advent-of-code")
val PRACTICE_FILE = ROOT_DIR.resolve("2026/days/day1/practice.txt").toFile
val INPUT_FILE = ROOT_DIR.resolve("2026/days/day1/input.txt").toFile

def read_file(file: File): Seq[String] = {
  require(file.exists)
  val src = Source.fromFile(file)
  val lines = src.getLines().toSeq
  src.close()
  lines
}

def get_numbers(file: File): Seq[Int] = {
  read_file(file).map(_.toInt)
}

/*
 * Read practice.txt, calculate frequency, and print the result.
 */

def by_freq(numbers: Seq[Int]) = numbers.groupBy(identity).view
  .mapValues(_.size)
  .toSeq
  .sortBy(_._2)
  .reverse

println("Most common (practice): " + by_freq(get_numbers(PRACTICE_FILE)).take(3).map(_._1).product)


/*
 * Now do the same with input.txt to solve the problem.
 */
println("Most common (input): " + by_freq(get_numbers(INPUT_FILE)).take(3).map(_._1).product)

/*
 * PART 2: Now, three least common.
 */
println("Least common (practice): " + by_freq(get_numbers(PRACTICE_FILE)).reverse.take(3).map(_._1).product)
println("Least common (input): " + by_freq(get_numbers(INPUT_FILE)).reverse.take(3).map(_._1).product)
