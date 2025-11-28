package modules.output

import modules.image.{Image, ImageChar}


trait Output {
  /**
   * Performs output operation for the given string.
   *
   * @return Either an OutputError or a successful result value.
   */
  def output(string : String): Either[OutputError, Unit]
}
