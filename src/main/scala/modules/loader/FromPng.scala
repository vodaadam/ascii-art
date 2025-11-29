package modules.loader

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

/**
 * PNG image loader.
 *
 * @param path path to PNG file
 */
final case class FromPng(path: String) extends FromFile(path) {

  /**
   * Decodes PNG file to BufferedImage.
   *
   * @param file input file
   * @return buffered image or load error
   */
  override protected def decode(file: File): Either[LoadError, BufferedImage] = {
    val name = file.getName.toLowerCase

    if (!name.endsWith(".png")) {
      return Left(LoadError.UnsupportedExtension(
        s"FromPng can handle only .png files, got '$name'"
      ))
    }

    try {
      val img = ImageIO.read(file)
      if (img == null)
        Left(LoadError.DecodeFailed(s"'$path' is not a valid PNG image"))
      else
        Right(img)
    } catch {
      case e: Exception =>
        Left(LoadError.DecodeFailed(e.getMessage))
    }
  }
}
