package image

import modules.image.{ImageRgb, RgbPixel}
import org.scalatest.funsuite.AnyFunSuite

class ImageRgbTest extends AnyFunSuite {

  test("constructor validates data size") {
    assertThrows[IllegalArgumentException] {
      new ImageRgb(2, 2, Vector(RgbPixel(0,0,0)))
    }
  }

  test("get and r,g,b accessors") {
    val img = new ImageRgb(1, 2, Vector(RgbPixel(10,20,30), RgbPixel(40,50,60)))
    assert(img.get(0, 0) == RgbPixel(10,20,30))
    assert(img.r(0, 0) == 10)
    assert(img.g(0, 0) == 20)
    assert(img.b(0, 0) == 30)
  }

  test("mapPixels applies function") {
    val img = new ImageRgb(1, 1, Vector(RgbPixel(10,20,30)))
    val mapped = img.mapPixels(p => RgbPixel(p.r+1, p.g+2, p.b+3)).asInstanceOf[ImageRgb]
    assert(mapped.get(0,0) == RgbPixel(11,22,33))
  }
}

