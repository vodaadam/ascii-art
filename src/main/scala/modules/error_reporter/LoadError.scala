package modules.error_reporter

// ----- chybový ADT (pro testovatelnost) -----
sealed trait LoadError extends Error
object LoadError {
  case object MissingImageArg extends LoadError
  case object MultipleImageArgs extends LoadError
  final case class UnsupportedExtension(ext: String) extends LoadError
  final case class FileNotFound(path: String) extends LoadError
  final case class DecodeFailed(msg: String) extends LoadError
  final case class InvalidRandomLimits(msg: String) extends LoadError
}
