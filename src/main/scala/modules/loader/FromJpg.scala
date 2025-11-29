package modules.loader

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

/**
 * JPG image loader.
 *
 * @param path path to JPG file
 */
final case class FromJpg(path: String) extends FromFile(path) {

  /**
   * Decodes JPG file to BufferedImage.
   *
   * @param file input file
   * @return buffered image or load error
   */
  override protected def decode(file: File): Either[LoadError, BufferedImage] = {
    val name = file.getName.toLowerCase

    if (!name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
      return Left(LoadError.UnsupportedExtension(
        s"FromJpg can handle only .jpg/.jpeg files, got '$name'"
      ))
    }

    try {
      val img = ImageIO.read(file)
      if (img == null)
        Left(LoadError.DecodeFailed(s"'$path' is not a valid JPG image"))
      else
        Right(img)
    } catch {
      case e: Exception =>
        Left(LoadError.DecodeFailed(e.getMessage))
    }
  }
}
