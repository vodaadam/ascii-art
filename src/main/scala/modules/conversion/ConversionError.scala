package modules.conversion

sealed trait ConversionError extends Error

object ConversionError {
  case object NullInputImage extends ConversionError

  case object EmptyInputImage extends ConversionError

  final case class InvalidImage(msg: String) extends ConversionError
}
