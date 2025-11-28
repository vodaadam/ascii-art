package image

import modules.image.{GreyPixel, RgbPixel}
import org.scalatest.funsuite.AnyFunSuite

class PixelTest extends AnyFunSuite {

  test("GreyPixel enforces value range") {
    assertThrows[IllegalArgumentException] {
      GreyPixel(-1)
    }
    assertThrows[IllegalArgumentException] {
      GreyPixel(256)
    }
    val p = GreyPixel(100)
    assert(p.value == 100)
  }

  test("RgbPixel enforces component range") {
    assertThrows[IllegalArgumentException] {
      RgbPixel(-1, 0, 0)
    }
    assertThrows[IllegalArgumentException] {
      RgbPixel(0, 0, 300)
    }
    val p = RgbPixel(1, 2, 3)
    assert(p.r == 1 && p.g == 2 && p.b == 3)
  }
}

