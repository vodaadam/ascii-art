package ui.detector.table_detector

import modules.ui.UiError
import modules.ui.detector.table_detector.CustomTableDetector
import org.scalatest.funsuite.AnyFunSuite

class CustomTableDetectorTest extends AnyFunSuite {

  test("detect custom-table") {
    val d = new CustomTableDetector
    val res = d.detect(List("custom-table", "abcd"))
    assert(res.isRight)
  }

  test("invalid arity is error") {
    val d = new CustomTableDetector
    val res = d.detect(List("custom-table"))
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.InvalidTableArg])
  }

  test("other args NotThisDetector") {
    val d = new CustomTableDetector
    val res = d.detect(List("table", "paulbourke"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

