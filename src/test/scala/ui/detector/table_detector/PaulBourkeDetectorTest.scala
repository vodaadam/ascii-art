package ui.detector.table_detector

import modules.conversion.PaulBourkeTable
import modules.ui.UiError
import modules.ui.detector.table_detector.PaulBourkeDetector
import org.scalatest.funsuite.AnyFunSuite

class PaulBourkeDetectorTest extends AnyFunSuite {

  test("detect paulbourke table") {
    val d = new PaulBourkeDetector
    val res = d.detect(List("table", "paulbourke"))
    assert(res.isRight)
    assert(res.toOption.get.isInstanceOf[PaulBourkeTable])
  }

  test("other table name returns NotThisDetector") {
    val d = new PaulBourkeDetector
    val res = d.detect(List("table", "density"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("invalid args format returns NotThisDetector") {
    val d = new PaulBourkeDetector
    val res = d.detect(List("paulbourke"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

