package modules.loader

/** Error ADT for image loading. */
sealed trait LoadError extends Error

object LoadError {

  /**
   * Unsupported file extension.
   *
   * @param ext extension description
   */
  final case class UnsupportedExtension(ext: String) extends LoadError

  /**
   * File not found.
   *
   * @param path file path
   */
  final case class FileNotFound(path: String) extends LoadError

  /**
   * Decoding failed.
   *
   * @param msg detail message
   */
  final case class DecodeFailed(msg: String) extends LoadError
}
