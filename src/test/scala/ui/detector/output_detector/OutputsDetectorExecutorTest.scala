package ui.detector.output_detector

import modules.ui.UiError
import modules.ui.detector.output_detector.{ConsoleOutputDetector, FileOutputDetector, OutputsDetectorExecutor}
import org.scalatest.funsuite.AnyFunSuite

class OutputsDetectorExecutorTest extends AnyFunSuite {

  test("returns first matching output detector") {
    val exec = new OutputsDetectorExecutor(
      List(new ConsoleOutputDetector, new FileOutputDetector)
    )

    val res = exec.detect(List("output-console"))
    assert(res.isRight)
  }

  test("returns NotThisDetector when none matches") {
    val exec = new OutputsDetectorExecutor(
      List(new FileOutputDetector)
    )

    val res = exec.detect(List("output-console"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("returns NotThisDetector for not implemented output") {
    val exec = new OutputsDetectorExecutor(
      List(
        new FileOutputDetector,
        new ConsoleOutputDetector
      )
    )

    val res = exec.detect(List("output-cloud"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

