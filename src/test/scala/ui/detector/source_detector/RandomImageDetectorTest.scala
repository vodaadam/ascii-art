package ui.detector.source_detector

import modules.ui.UiError
import modules.ui.detector.source_detector.RandomImageDetector
import org.scalatest.funsuite.AnyFunSuite

class RandomImageDetectorTest extends AnyFunSuite {

  test("detect image-random") {
    val d = new RandomImageDetector
    val res = d.detect(List("image-random"))
    assert(res.isRight)
  }

  test("other args NotThisDetector") {
    val d = new RandomImageDetector
    val res = d.detect(List("image", "a.png"))
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}
