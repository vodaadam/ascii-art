package modules.output

import modules.conversion.image.{Image, ImageChar}
import modules.error_reporter.OutputError
import modules.error_reporter.OutputError.*
import java.nio.file.{Files, Paths}
import java.nio.charset.StandardCharsets

/**
 * Saves ASCII image into a text file (.txt).
 *
 * @param path path to the file, e.g. "output.txt"
 */
final class FileOutput(path: String) extends Output[Unit] {

  // Normalized path to the output file
  private val filePath = Paths.get(path)

  override def output(img: Image): Either[OutputError, Unit] = {
    // Basic null check for safety
    if (img == null)
      return Left(NullInputImage)

    img match {
      case ch: ImageChar =>
        if (ch.width == 0 || ch.height == 0)
          Left(EmptyInputImage)
        else {
          // Try to save rendered ASCII image as UTF-8 text
          try {
            Files.writeString(filePath, ch.render, StandardCharsets.UTF_8)
            Right(())
          } catch {
            case ex: Throwable =>
              Left(FileWriteFailed(s"Failed to write file '$path': ${ex.getMessage}"))
          }
        }

      case other =>
        Left(
          UnsupportedImageType(
            s"FileOutput can only save ImageChar, got ${other.getClass.getSimpleName}"
          )
        )
    }
  }
}
