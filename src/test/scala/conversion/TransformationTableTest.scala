package conversion

import modules.conversion.TransformationTable
import modules.image.{GreyPixel, ImageChar, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class TransformationTableTest extends AnyFunSuite {

  private class DummyTable extends TransformationTable {
    override protected def map(g: GreyPixel): Char = (g.value % 2) match {
      case 0 => 'E'
      case _ => 'O'
    }
  }

  test("mapImage keeps dimensions") {
    val pixels = Vector(GreyPixel(0), GreyPixel(1), GreyPixel(2), GreyPixel(3))
    val grey = new ImageGrey(2, 2, pixels)
    val table = new DummyTable

    val out: ImageChar = table.mapImage(grey)

    assert(out.width == 2)
    assert(out.height == 2)
  }
}

