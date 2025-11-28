package modules.ui

sealed trait UiError extends Error
object UiError {
  case object MultipleImageArgs extends UiError
  final case class UnsupportedExtension(ext: String) extends UiError
  final case class TypeMismatch(msg: String) extends UiError
  final case class InvalidNumberOfArguments(msg: String) extends UiError
  final case class EmptyTransformationTable(msg: String) extends UiError
  final case class UnsupportedTransformationTable(msg: String) extends UiError
  final case class EmptyFilter(msg: String) extends UiError
  final case class EmptyOutput(msg: String) extends UiError
  final case class EmptySource(msg: String) extends UiError
  final case class InvalidUiArgs(msg: String) extends UiError
  final case class UnexpectedValue(msg: String) extends UiError
  final case class InvalidFilterArg(msg: String) extends UiError
  final case class InvalidOutputArg(msg: String) extends UiError
  final case class InvalidSourceArg(msg: String) extends UiError
  final case class InvalidTableArg(msg: String) extends UiError
  final case class UnknownArgument(msg: String) extends UiError
  case object MissingTableArg extends UiError
  case object MissingImageSource extends UiError
  case object NotThisDetector extends UiError
  case object DefaultError extends UiError
  case object MissingOutput extends UiError
  case object MissingTable extends UiError
  case object MultipleImageSources extends UiError
  case object MultipleTables extends UiError
  case object InvalidImageArg extends UiError
}