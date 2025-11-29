package conversion

import modules.conversion.DensityBucketsTable
import modules.image.GreyPixel
import org.scalatest.funsuite.AnyFunSuite

class DensityBucketsTableTest extends AnyFunSuite {

  test("index returns last bucket when no bucket matches") {
    val table = new DensityBucketsTable
    val idx = table.index(GreyPixel(255))
    assert(idx == table.transformationSpec.length - 1)
  }


  test("map returns correct char for interval") {
    val table = new DensityBucketsTable
    val ch = table.map(GreyPixel(0))
    assert(ch == '@')
  }
}
