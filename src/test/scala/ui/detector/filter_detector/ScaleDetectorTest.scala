package ui.detector.filter_detector

import modules.ui.UiError
import modules.ui.detector.filter_detector.ScaleDetector
import org.scalatest.funsuite.AnyFunSuite

class ScaleDetectorTest extends AnyFunSuite {

  test("detect valid scale") {
    val d = new ScaleDetector
    val res = d.detect(List("scale", "2.0"))
    assert(res.isRight)
  }

  test("non-numeric scale is error") {
    val d = new ScaleDetector
    val res = d.detect(List("scale", "abc"))
    assert(res.isLeft)
  }

  test("wrong arity is error") {
    val d = new ScaleDetector
    val res = d.detect(List("scale", "2.0", "extra"))
    assert(res.isLeft)
  }

  test("other parameter returns NotThisDetector") {
    val d = new ScaleDetector
    val res = d.detect(List("brightness", "10"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

