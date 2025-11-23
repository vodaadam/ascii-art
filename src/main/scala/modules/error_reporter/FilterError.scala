package modules.error_reporter

// ----- chybový ADT (pro testovatelnost) -----
sealed trait FilterError extends Error

object FilterError {
  case object NullInputImage extends FilterError

  case object EmptyInputImage extends FilterError
  
  final case class InvalidScale(msg: String) extends FilterError
  
  final case class InvalidDimensions(msg: String) extends FilterError
  final case class ScaleIsTooHigh(msg: String) extends FilterError
}
