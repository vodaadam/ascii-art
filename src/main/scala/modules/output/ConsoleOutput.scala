package modules.output

import OutputError.*
import modules.image.{Image, ImageChar}

/** Prints ASCII image to the console. */
final class ConsoleOutput extends Output {

  override def output(string: String): Either[OutputError, Unit] = {
    println(string)
    Right(())
  }
}
