package modules.output

import OutputError.*
import modules.image.{Image, ImageChar}

import java.io.IOException
import java.nio.file.{Files, Paths}
import java.nio.charset.StandardCharsets

/**
 * Saves ASCII image into a text file (.txt).
 *
 * @param path path to the file, e.g. "output.txt"
 */
final class FileOutput(path: String) extends Output {


  override def output(img: ImageChar): Either[OutputError, Unit] = {
    val filePath = Paths.get(path)
    if (Files.exists(filePath))
      return Left(FilePathExists("File $path already exists."))
    try {
      Files.writeString(filePath, img.toString, StandardCharsets.UTF_8)
      Right(())
    } catch {
      case ex: IOException =>
        Left(OutputError.WriteFailed(ex.getMessage))
    }
  }
}
