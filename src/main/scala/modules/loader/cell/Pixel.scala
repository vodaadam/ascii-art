package modules.loader.cell

import modules.conversion.image.ImagePixel

trait Pixel extends Cell

final case class GreyPixel(gray: Int) extends Pixel {
  require(gray >= 0 && gray <= 255, s"Gray out of range: $gray")
}

final case class RgbPixel(r: Int, g: Int, b: Int) extends Pixel {
  require(r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255,
    s"RGB out of range: ($r,$g,$b)")
}
