package modules.conversion.tables

//custom nepotrebuji uz linearni tabulka
final class CustomLinearTable(override val scale: Vector[Char]) extends LinearTable {
  require(scale.nonEmpty, "Scale cannot be empty")
}
