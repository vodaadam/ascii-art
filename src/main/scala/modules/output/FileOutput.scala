package modules.output

import OutputError.*

import java.io.IOException
import java.nio.file.{Files, Paths}
import java.nio.charset.StandardCharsets

/**
 * Saves ASCII image into a text file.
 *
 * @param path path to output file
 */
final class FileOutput(path: String) extends Output {

  /**
   * Writes string to file.
   *
   * @param string ASCII art text
   * @return success or output error
   */
  override def output(string: String): Either[OutputError, Unit] = {
    val filePath = Paths.get(path)
    if (Files.exists(filePath))
      return Left(FilePathExists(s"File $path already exists."))

    try {
      Files.writeString(filePath, string, StandardCharsets.UTF_8)
      Right(())
    } catch {
      case ex: IOException =>
        Left(OutputError.WriteFailed(ex.getMessage))
    }
  }
}
