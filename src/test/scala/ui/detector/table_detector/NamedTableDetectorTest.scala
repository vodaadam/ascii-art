package ui.detector.table_detector

import modules.conversion.{LinearTable, TransformationTable}
import modules.ui.UiError
import modules.ui.detector.table_detector.NamedTableDetector
import org.scalatest.funsuite.AnyFunSuite

class NamedTableDetectorTest extends AnyFunSuite {

  private class DummyTableDetector extends NamedTableDetector("dummy") {
    override protected def buildTable(): TransformationTable =
      new LinearTable(Vector('a', 'b'))
  }

  test("detect matches correct table name") {
    val d = new DummyTableDetector
    val res = d.detect(List("table", "dummy"))
    assert(res.isRight)
  }

  test("detect with different name returns NotThisDetector") {
    val d = new DummyTableDetector
    val res = d.detect(List("table", "other"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("invalid args format returns NotThisDetector") {
    val d = new DummyTableDetector
    val res = d.detect(List("dummy"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

