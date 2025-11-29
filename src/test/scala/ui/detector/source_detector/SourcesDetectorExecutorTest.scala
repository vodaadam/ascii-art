package ui.detector.source_detector

import modules.ui.UiError
import modules.ui.detector.source_detector.{FromJpgDetector, FromPngDetector, RandomImageDetector, SourcesDetectorExecutor}
import org.scalatest.funsuite.AnyFunSuite

class SourcesDetectorExecutorTest extends AnyFunSuite {

  test("returns first matching source detector") {
    val exec = new SourcesDetectorExecutor(
      List(new FromJpgDetector, new FromPngDetector, new RandomImageDetector)
    )

    val res = exec.detect(List("image-random"))
    assert(res.isRight)
  }

  test("returns NotThisDetector when none matches") {
    val exec = new SourcesDetectorExecutor(
      List(new FromJpgDetector)
    )

    val res = exec.detect(List("table", "paulbourke"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

