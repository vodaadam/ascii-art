package modules.loader

import modules.loader.ImageRgb
import modules.loader.decoder.*

import java.io.File
import javax.imageio.ImageIO

final class ImagePath(path: String, bg: (Int, Int, Int) = (255, 255, 255)) extends ImageSource {
  override def load(): ImageRgb = {
    val file = new File(path)
    require(file.exists() && file.isFile, s"Image not found: $path")

    val bi = ImageIO.read(file)
    if (bi == null) throw new IllegalArgumentException(s"Unsupported or corrupt image: $path")

    val ext = {
      val dot = path.lastIndexOf('.')
      if (dot >= 0 && dot < path.length - 1) path.substring(dot + 1).toLowerCase else ""
    }

    val decoder: Decoder = ext match {
      case "jpg" | "jpeg" => DecoderJpg()
      case "png" => DecoderPng(bg)
      case _ =>
        // Fallback – rozhodni podle alfy v BufferedImage
        if (bi.getColorModel.hasAlpha) DecoderPng(bg) else DecoderJpg()
    }

    decoder.decode(bi)
  }
}
