package modules

import java.io.File
import javax.imageio.ImageIO

/**
 * Minimal viable pipeline:
 *  1) Load image from file (JPG/PNG/GIF via ImageIO)
 *  2) Convert to grayscale using 0.3 R + 0.59 G + 0.11 B
 *  3) Map grayscale to ASCII using a default linear table
 *  4) Print to console
 *
 * No external libs; single file for clarity. Keep UI & logic roughly separated.
 */
object Main {
  def main(args: Array[String]): Unit = {
    val cfg = Cli.parse(args.toList) match {
      case Right(c) => c
      case Left(err) =>
        Console.err.println(err)
        Console.err.println(Cli.help)
        sys.exit(1)
    }

    val img = ImageLoader.fromPath(cfg.imagePath)
    val gray = Grayscale.fromBuffered(img)
    val ascii = Ascii.convert(gray, Ascii.DefaultTable)
    println(ascii)
  }
}

// ----------------------------- UI (very small) -----------------------------
final case class Config(imagePath: String)

object Cli {
  val help: String =
    """
      |Usage:
      |  sbt run -- --image path/to/file.{jpg|png|gif}
      |
      |Example:
      |  sbt run -- --image examples/lena.png
      |""".stripMargin

  def parse(args: List[String]): Either[String, Config] = args match {
    case "--image" :: path :: Nil => Right(Config(path))
    case other => Left(s"Invalid arguments: ${other.mkString(" ")}")
  }
}

// ----------------------------- Model -----------------------------
final case class GrayImage(width: Int, height: Int, data: Vector[Int]) {
  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch")
  @inline def index(x: Int, y: Int): Int = y * width + x
  @inline def apply(x: Int, y: Int): Int = data(index(x, y))
}

// ----------------------------- Image Loading -----------------------------
object ImageLoader {
  def fromPath(path: String): java.awt.image.BufferedImage = {
    val f = new File(path)
    if (!f.exists()) throw new IllegalArgumentException(s"Image not found: $path")
    val img = ImageIO.read(f)
    if (img == null) throw new IllegalArgumentException(s"Unsupported image format for: $path")
    img
  }
}

// ----------------------------- Grayscale -----------------------------
object Grayscale {
  /** Convert BufferedImage to GrayImage [0..255] using 0.3R + 0.59G + 0.11B */
  def fromBuffered(img: java.awt.image.BufferedImage): GrayImage = {
    val w = img.getWidth
    val h = img.getHeight
    val buf = Vector.newBuilder[Int]
    buf.sizeHint(w * h)
    var y = 0
    while (y < h) {
      var x = 0
      while (x < w) {
        val rgb = img.getRGB(x, y)
        val r = (rgb >> 16) & 0xFF
        val g = (rgb >> 8) & 0xFF
        val b = rgb & 0xFF
        val gray = clamp((0.3 * r + 0.59 * g + 0.11 * b).round.toInt)
        buf += gray
        x += 1
      }
      y += 1
    }
    GrayImage(w, h, buf.result())
  }

  @inline private def clamp(v: Int): Int =
    if (v < 0) 0 else if (v > 255) 255 else v
}

// ----------------------------- ASCII conversion -----------------------------
object Ascii {
  /** Default linear table from dark->light. Adjust to taste. */
  val DefaultTable: String = "@%#*+=-:. "

  def convert(img: GrayImage, table: String): String = {
    require(table.nonEmpty, "ASCII table must not be empty")
    val maxIdx = table.length - 1
    val sb = new StringBuilder(img.height * (img.width + 1))
    var y = 0
    while (y < img.height) {
      var x = 0
      while (x < img.width) {
        val g = img(x, y)
        val idx = (g * maxIdx) / 255 // linear mapping 0..255 → 0..(n-1)
        sb.append(table.charAt(idx))
        x += 1
      }
      sb.append('\n')
      y += 1
    }
    sb.toString()
  }
}
