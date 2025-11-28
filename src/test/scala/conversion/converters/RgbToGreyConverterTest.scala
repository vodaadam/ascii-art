package conversion.converters

import modules.conversion.converters.RgbToGreyConverter
import modules.image.{ImageGrey, ImageRgb, RgbPixel}
import org.scalatest.funsuite.AnyFunSuite

class RgbToGreyConverterTest extends AnyFunSuite {

  test("convert single pixel") {
    val rgb = new ImageRgb(1, 1, Vector(RgbPixel(255, 0, 0)))
    val converter = new RgbToGreyConverter

    val grey: ImageGrey = converter.convert(rgb)
    val v = grey.grey(0,0)

    assert(v >= 0 && v <= 255)
  }

  test("convert preserves dimensions") {
    val rgb = new ImageRgb(2, 3, Vector.fill(6)(RgbPixel(10,20,30)))
    val converter = new RgbToGreyConverter

    val grey = converter.convert(rgb)
    assert(grey.width == 2)
    assert(grey.height == 3)
  }
}

