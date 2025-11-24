package modules.error_reporter

// ----- error ADT for output (for testability) -----
sealed trait OutputError extends Error

object OutputError {
  /** Input image was null. */
  case object NullInputImage extends OutputError

  /** Image has zero width or height. */
  case object EmptyInputImage extends OutputError

  /**
   * Image type is not supported by the given output implementation,
   * e.g. a non-ImageChar image for ASCII output.
   */
  final case class UnsupportedImageType(msg: String) extends OutputError

  /**
   * Writing to a file has failed (I/O error, invalid path, etc.).
   */
  final case class FileWriteFailed(msg: String) extends OutputError
}
