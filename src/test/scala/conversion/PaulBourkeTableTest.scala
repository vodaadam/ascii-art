package conversion

import modules.conversion.PaulBourkeTable
import modules.image.GreyPixel
import org.scalatest.funsuite.AnyFunSuite

class PaulBourkeTableTest extends AnyFunSuite {

  test("default scale is non-empty and has expected length") {
    val table = new PaulBourkeTable()
    assert(table.scale.nonEmpty)
    assert(table.scale.length > 50)
  }

  test("maps 0 grey to darkest character") {
    val table = new PaulBourkeTable()
    val ch = table.map(GreyPixel(0))
    assert(ch == table.scale.head)
  }

  test("maps 255 grey to brightest character") {
    val table = new PaulBourkeTable()
    val ch = table.map(GreyPixel(255))
    assert(ch == table.scale.last)
  }

  test("constructor fails for empty custom scale") {
    assertThrows[IllegalArgumentException] {
      new PaulBourkeTable(Vector.empty)
    }
  }
}

