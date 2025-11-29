package modules.image

/** Base pixel marker trait. */
sealed trait Pixel

/**
 * Greyscale pixel 0..255.
 *
 * @param value grey intensity
 */
final case class GreyPixel(value: Int) extends Pixel {
  val MAX_VALUE = 255
  require(value >= 0 && value <= MAX_VALUE, s"Gray out of range: $value")
}

/**
 * RGB pixel 0..255 for each channel.
 *
 * @param r red channel
 * @param g green channel
 * @param b blue channel
 */
final case class RgbPixel(r: Int, g: Int, b: Int) extends Pixel {
  require(r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255,
    s"RGB out of range: ($r,$g,$b)")
}
