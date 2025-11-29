package modules.output

/** Output target for ASCII text. */
trait Output {

  /**
   * Performs output operation.
   *
   * @param string ASCII art text
   * @return success or output error
   */
  def output(string : String): Either[OutputError, Unit]
}
