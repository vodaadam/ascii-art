package modules.loader

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

final case class FromPng(override val path: String) extends FromFile(path) {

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
