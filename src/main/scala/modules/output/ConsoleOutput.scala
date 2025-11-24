package modules.output

import modules.conversion.image.{Image, ImageChar}
import modules.error_reporter.OutputError
import modules.error_reporter.OutputError.*

/** Prints ASCII image to the console. */
final class ConsoleOutput extends Output[Unit] {

  override def output(img: Image): Either[OutputError, Unit] = {
    if (img == null)
      return Left(NullInputImage)

    img match {
      case ch: ImageChar =>
        // Check for empty image (zero width or height)
        if (ch.width == 0 || ch.height == 0)
          Left(EmptyInputImage)
        else {
          print(ch.render)
          Right(())
        }

      case other =>
        Left(
          UnsupportedImageType(
            s"ConsoleOutput can only display ImageChar, got ${other.getClass.getSimpleName}"
          )
        )
    }
  }
}
