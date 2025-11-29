package ui.detector.filter_detector

import modules.ui.UiError
import modules.ui.detector.filter_detector.{BrightnessDetector, FiltersDetectorExecutor, InvertDetector}
import org.scalatest.funsuite.AnyFunSuite

class FiltersDetectorExecutorTest extends AnyFunSuite {

  test("returns first matching detector result") {
    val exec = new FiltersDetectorExecutor(
      List(
        new InvertDetector,
        new BrightnessDetector
      )
    )

    val res = exec.detect(List("brightness", "10"))
    assert(res.isRight)
  }

  test("returns NotThisDetector if none matches") {
    val exec = new FiltersDetectorExecutor(
      List(new InvertDetector)
    )

    val res = exec.detect(List("brightness", "10"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
  test("returns InvalidFilterArgb because invert cannot have any parameter") {
    val exec = new FiltersDetectorExecutor(
      List(
        new InvertDetector,
        new BrightnessDetector
      )
    )

    val res = exec.detect(List("invert", "10"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

