package ui.detector.output_detector

import modules.ui.UiError
import modules.ui.detector.output_detector.FileOutputDetector
import org.scalatest.funsuite.AnyFunSuite

class FileOutputDetectorTest extends AnyFunSuite {

  test("detects output-file with path") {
    val d = new FileOutputDetector
    val res = d.detect(List("output-file", "a.txt"))
    assert(res.isRight)
  }

  test("invalid arity is error") {
    val d = new FileOutputDetector
    val res = d.detect(List("output-file"))
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.InvalidOutputArg])
  }

  test("other args NotThisDetector") {
    val d = new FileOutputDetector
    val res = d.detect(List("output-console"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

