/*
 * DAY 2
 *
 * Problem: https://adventofcode.com/2026/day/2
 */

import java.nio.file.Path
import java.io.File
import scala.io.Source
import scala.util.Using

val HOME_DIR = System.getProperty("user.home")
val ROOT_DIR = Path.of(HOME_DIR, "code/advent-of-code")
val INPUT_FILE = ROOT_DIR.resolve("2026/days/day2/input.txt").toFile

def read_file(file: File): Seq[String] = {
  require(file.exists)
  val src = Source.fromFile(file)
  val lines = src.getLines().toSeq
  src.close()
  lines
}

/*
 * Check how we work on test data.
 */
def distance_to_next(map: String, target: Char, start_at: Char = 'r', already_travelled: Int = 0): Int = {
  // The most we ever have to travel is two MAP lengths.
  val start_at_index = map.indexOf(start_at)
  val local_map = map.substring(start_at_index + 1) + map
  val go_to = local_map.indexOf(target)
  val distance = go_to + already_travelled + 1

  // println(s"distance_to_next($target, $start_at, $already_travelled): $go_to - $start_at_index + $already_travelled + 1 = $distance")
  distance
}

def total_distance(map: String, program: Seq[Char], start_at_initial: Char = 'r'): Int = {
  val (distance, _) = program.foldLeft((0, start_at_initial))((carry, next_char) => {
    // println(s"($carry, $next_char)")
    carry match {
      case (acc_distance, start_at) => (distance_to_next(map, next_char, start_at, acc_distance), next_char)
    }
  })
  distance
}

val MAP = "roygbv"
val EXAMPLES = Map(
  "obbvb" -> 16,
  "roygbv" -> 11,
  "vbgyor" -> 30,
  "vvvvvv" -> 35
)

assert(distance_to_next(MAP, 'o') == 1)
assert(distance_to_next(MAP, 'r') == 6)

for ((program, expected) <- EXAMPLES) {
  val distance = total_distance(MAP, program)
  if (expected != distance) {
    println(s"Executed program '$program' to get distance $distance but expected $expected.")
  }
}

// Final answer!
val input_program = read_file(INPUT_FILE).mkString.strip()
val input_distance = total_distance(MAP, input_program)
println(s"Input file distance: $input_distance")