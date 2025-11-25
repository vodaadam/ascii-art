package modules.output

// ----- error ADT for output (for testability) -----
sealed trait OutputError extends Error

object OutputError{
  final case class FilePathExists(msg: String) extends OutputError
  
  final case class WriteFailed(msg: String) extends OutputError
}
