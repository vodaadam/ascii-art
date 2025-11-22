package modules.conversion.tables

final class RandomLinearTable(override val scale: Vector[Char]) extends LinearTable {
  require(scale.nonEmpty, "Scale cannot be empty")
}
