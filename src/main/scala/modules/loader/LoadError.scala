package modules.loader

sealed trait LoadError extends Error
object LoadError {
  final case class UnsupportedExtension(ext: String) extends LoadError
  final case class FileNotFound(path: String) extends LoadError
  final case class DecodeFailed(msg: String) extends LoadError
}
