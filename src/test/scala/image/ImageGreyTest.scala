package image

import modules.image.{GreyPixel, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class ImageGreyTest extends AnyFunSuite {

  test("constructor validates dimensions and data size") {
    assertThrows[IllegalArgumentException] {
      new ImageGrey(2, 2, Vector(GreyPixel(0), GreyPixel(1), GreyPixel(2)))
    }
  }

  test("get returns correct pixel") {
    val img = new ImageGrey(2, 1, Vector(GreyPixel(10), GreyPixel(20)))
    assert(img.get(0, 0) == GreyPixel(10))
    assert(img.get(1, 0) == GreyPixel(20))
  }

  test("grey returns 0..255") {
    val img = new ImageGrey(2, 1, Vector(GreyPixel(0), GreyPixel(255)))
    assert(img.grey(0, 0) == 0)
    assert(img.grey(1, 0) == 255)
  }

  test("mapPixels applies function to all pixels") {
    val img = new ImageGrey(2, 1, Vector(GreyPixel(10), GreyPixel(20)))
    val mapped = img.mapPixels(p => GreyPixel(p.value + 1)).asInstanceOf[ImageGrey]
    assert(mapped.grey(0, 0) == 11)
    assert(mapped.grey(1, 0) == 21)
  }
}

