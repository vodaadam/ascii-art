package conversion.converters

import modules.conversion.LinearTable
import modules.conversion.converters.GreyToAsciiConverter
import modules.image.{GreyPixel, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class GreyToAsciiConverterTest extends AnyFunSuite {

  test("converter uses table for mapping") {
    val grey = new ImageGrey(2, 1, Vector(GreyPixel(0), GreyPixel(255)))
    val table = new LinearTable(Vector('a', 'b'))
    val converter = new GreyToAsciiConverter(table)

    val charImg = converter.convert(grey)
    assert(charImg.width == 2)
    assert(charImg.height == 1)
  }
}

