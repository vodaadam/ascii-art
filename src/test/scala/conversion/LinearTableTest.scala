package conversion

import modules.conversion.LinearTable
import modules.image.GreyPixel
import org.scalatest.funsuite.AnyFunSuite

class LinearTableTest extends AnyFunSuite {

  test("constructor requires non-empty scale") {
    assertThrows[IllegalArgumentException] {
      new LinearTable(Vector())
    }
  }

  test("index maps grey 0..255 into scale range") {
    val table = new LinearTable(Vector('a', 'b', 'c'))
    assert(table.index(GreyPixel(0)) == 0)
    assert(table.index(GreyPixel(255)) == 2)
  }

  test("map maps grey pixel to corresponding char") {
    val table = new LinearTable(Vector('a', 'b', 'c'))
    val ch = table.map(GreyPixel(128))
    assert(Set('a','b','c').contains(ch))
  }
}

