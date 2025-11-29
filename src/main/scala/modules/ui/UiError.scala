package modules.ui

/** Error ADT for UI and argument parsing. */
sealed trait UiError extends Error

object UiError {
  /** Multiple image args in raw CLI. */
  case object MultipleImageArgs extends UiError

  /** Unsupported extension in UI context. */
  final case class UnsupportedExtension(ext: String) extends UiError

  /** Mismatched types in UI. */
  final case class TypeMismatch(msg: String) extends UiError

  /** Wrong number of arguments. */
  final case class InvalidNumberOfArguments(msg: String) extends UiError

  /** Empty transformation table. */
  final case class EmptyTransformationTable(msg: String) extends UiError

  /** Unsupported table type. */
  final case class UnsupportedTransformationTable(msg: String) extends UiError

  /** Missing or empty filter. */
  final case class EmptyFilter(msg: String) extends UiError

  /** Missing or empty output. */
  final case class EmptyOutput(msg: String) extends UiError

  /** Missing or empty source. */
  final case class EmptySource(msg: String) extends UiError

  /** Invalid combination of UI args. */
  final case class InvalidUiArgs(msg: String) extends UiError

  /** Unexpected value without parameter name. */
  final case class UnexpectedValue(msg: String) extends UiError

  /** Filter arg is invalid. */
  final case class InvalidFilterArg(msg: String) extends UiError

  /** Output arg is invalid. */
  final case class InvalidOutputArg(msg: String) extends UiError

  /** Source arg is invalid. */
  final case class InvalidSourceArg(msg: String) extends UiError

  /** Table arg is invalid. */
  final case class InvalidTableArg(msg: String) extends UiError

  /** Unknown argument or combination. */
  final case class UnknownArgument(msg: String) extends UiError

  /** Missing table argument. */
  case object MissingTableArg extends UiError

  /** Missing image source. */
  case object MissingImageSource extends UiError

  /** Internal marker for "not handled here". */
  case object NotThisDetector extends UiError

  /** Default generic error. */
  case object DefaultError extends UiError

  /** Missing any output definition. */
  case object MissingOutput extends UiError

  /** Missing table definition. */
  case object MissingTable extends UiError

  /** More than one image source. */
  case object MultipleImageSources extends UiError

  /** More than one table. */
  case object MultipleTables extends UiError

  /** Invalid image argument. */
  case object InvalidImageArg extends UiError
}
