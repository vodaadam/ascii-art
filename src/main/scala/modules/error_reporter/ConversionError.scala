package modules.error_reporter

sealed trait ConversionError extends Error

object ConversionError {
  case object NullInputImage extends ConversionError

  case object EmptyInputImage extends ConversionError
  
}
