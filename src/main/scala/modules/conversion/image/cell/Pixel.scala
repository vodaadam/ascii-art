package modules.conversion.image.cell

sealed trait Pixel extends Cell

final case class GreyPixel(value: Int) extends Pixel {
  val MAX_VALUE = 255
  require(value >= 0 && value <= MAX_VALUE, s"Gray out of range: $value")
}

final case class RgbPixel(r: Int, g: Int, b: Int) extends Pixel {
  require(r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255,
    s"RGB out of range: ($r,$g,$b)")
}
