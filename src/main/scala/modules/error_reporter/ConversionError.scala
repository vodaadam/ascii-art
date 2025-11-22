package modules.error_reporter

// ----- chybový ADT (pro testovatelnost) -----
sealed trait ConversionError extends Error

object ConversionError {
  case object NullInputImage extends ConversionError

  case object EmptyInputImage extends ConversionError

  final case class InvalidDimensions(msg: String) extends ConversionError

  final case class UnsupportedColorModel(msg: String) extends ConversionError

  final case class PixelConversionFailed(msg: String) extends ConversionError

  final case class EmptyTransformationTable(msg: String) extends ConversionError

  final case class UnsupportedTransformationTable(msg: String) extends ConversionError

  final case class InvalidNumberOfArguments(msg: String) extends ConversionError

  case object MissingTableArg extends ConversionError
}
