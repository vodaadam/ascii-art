package modules.conversion.tables

final class CustomLinearTable(override val scale: Vector[Char]) extends LinearTable {
  require(scale.nonEmpty, "Scale cannot be empty")
}
