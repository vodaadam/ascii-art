package conversion.converters

import modules.conversion.converters.CharToStringConverter
import modules.image.ImageChar
import org.scalatest.funsuite.AnyFunSuite

class CharToStringConverterTest extends AnyFunSuite {

  test("convert simple image to string") {
    val img = new ImageChar(2, 2, Vector('a','b','c','d'))
    val converter = new CharToStringConverter

    val s = converter.convert(img)
    assert(s == "ab\ncd")
  }

  test("single row has no trailing newline") {
    val img = new ImageChar(3, 1, Vector('x','y','z'))
    val converter = new CharToStringConverter

    val s = converter.convert(img)
    assert(s == "xyz")
    assert(!s.endsWith("\n"))
  }
}
