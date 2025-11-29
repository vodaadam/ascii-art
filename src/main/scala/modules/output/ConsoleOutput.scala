package modules.output

/** Prints ASCII image to the console. */
final class ConsoleOutput extends Output {

  /**
   * Writes string to stdout.
   *
   * @param string ASCII art text
   * @return success or output error
   */
  override def output(string: String): Either[OutputError, Unit] = {
    println(string)
    Right(())
  }
}
