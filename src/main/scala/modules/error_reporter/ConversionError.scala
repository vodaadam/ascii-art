package modules.error_reporter

// ----- chybový ADT (pro testovatelnost) -----
sealed trait ConversionError extends Error

object ConversionError {
  /** Vstupní obrázek je null */
  case object NullInputImage extends ConversionError

  /** Obrázek má nulovou šířku nebo výšku */
  case object EmptyInputImage extends ConversionError

  /** Pro případy, kdy rozměry nebo parametry obrázku nedávají smysl */
  final case class InvalidDimensions(msg: String) extends ConversionError

  /** Pro situace, kdy narazíš na nečekaný typ/format/color model obrázku */
  final case class UnsupportedColorModel(msg: String) extends ConversionError

  /** Obecná chyba při převodu pixelů (např. overflow, nevalidní hodnoty apod.) */
  final case class PixelConversionFailed(msg: String) extends ConversionError
}
