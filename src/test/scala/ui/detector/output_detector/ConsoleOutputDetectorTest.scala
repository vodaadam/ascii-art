package ui.detector.output_detector

import modules.ui.UiError
import modules.ui.detector.output_detector.ConsoleOutputDetector
import org.scalatest.funsuite.AnyFunSuite

class ConsoleOutputDetectorTest extends AnyFunSuite {

  test("detects output-console") {
    val d = new ConsoleOutputDetector
    val res = d.detect(List("output-console"))
    assert(res.isRight)
  }

  test("other args NotThisDetector") {
    val d = new ConsoleOutputDetector
    val res = d.detect(List("output-file", "a.txt"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

