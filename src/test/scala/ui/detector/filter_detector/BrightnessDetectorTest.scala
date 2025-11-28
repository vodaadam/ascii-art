package ui.detector.filter_detector

import modules.ui.UiError
import modules.ui.detector.filter_detector.BrightnessDetector
import org.scalatest.funsuite.AnyFunSuite

class BrightnessDetectorTest extends AnyFunSuite {

  test("detects valid brightness") {
    val d = new BrightnessDetector
    val res = d.detect(List("brightness", "10"))
    assert(res.isRight)
  }

  test("invalid value is error") {
    val d = new BrightnessDetector
    val res = d.detect(List("brightness", "x"))
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.InvalidFilterArg])
  }

  test("wrong arity is error") {
    val d = new BrightnessDetector
    val res = d.detect(List("brightness", "10", "20"))
    assert(res.isLeft)
  }

  test("other param leads to NotThisDetector") {
    val d = new BrightnessDetector
    val res = d.detect(List("invert"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

