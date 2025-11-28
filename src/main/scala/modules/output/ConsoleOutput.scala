package modules.output

/** Prints ASCII image to the console. */
final class ConsoleOutput extends Output {

  override def output(string: String): Either[OutputError, Unit] = {
    println(string)
    Right(())
  }
}
