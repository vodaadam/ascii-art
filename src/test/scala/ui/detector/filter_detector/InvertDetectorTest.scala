package ui.detector.filter_detector

import modules.ui.UiError
import modules.ui.detector.filter_detector.InvertDetector
import org.scalatest.funsuite.AnyFunSuite

class InvertDetectorTest extends AnyFunSuite {

  test("detect invert without args") {
    val d = new InvertDetector
    val res = d.detect(List("invert"))
    assert(res.isRight)
  }

  test("invert with extra args is error") {
    val d = new InvertDetector
    val res = d.detect(List("invert", "x"))
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.InvalidFilterArg])
  }

  test("other param leads to NotThisDetector") {
    val d = new InvertDetector
    val res = d.detect(List("brightness"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

