package modules.output

/** Error ADT for outputs. */
sealed trait OutputError extends Error

object OutputError {

  /**
   * Target file already exists.
   *
   * @param msg description
   */
  final case class FilePathExists(msg: String) extends OutputError

  /**
   * Writing to output failed.
   *
   * @param msg description
   */
  final case class WriteFailed(msg: String) extends OutputError
}
