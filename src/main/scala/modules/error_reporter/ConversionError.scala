package modules.error_reporter

// ----- chybový ADT (pro testovatelnost) -----
sealed trait ConversionError extends Error

object ConversionError {
  case object NullInputImage extends ConversionError

  case object EmptyInputImage extends ConversionError
  
}
