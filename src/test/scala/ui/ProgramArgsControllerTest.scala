package ui

import modules.filters.dispatchers.{BrightnessDispatcher, InvertDispatcher, ScaleDispatcher}
import modules.ui.{ProgramArgsController, UiError}
import modules.ui.detector.filter_detector.*
import modules.ui.detector.output_detector.*
import modules.ui.detector.source_detector.*
import modules.ui.detector.table_detector.*
import org.scalatest.funsuite.AnyFunSuite

class ProgramArgsControllerTest extends AnyFunSuite {

  private def controller: ProgramArgsController = {
    val sources = new SourcesDetectorExecutor(List(
      new FromJpgDetector,
      new FromPngDetector,
      new RandomImageDetector
    ))
    val tables = new TablesDetectorExecutor(List(
      new PaulBourkeDetector,
      new DensityBucketsDetector,
      new CustomTableDetector
    ))
    val filters = new FiltersDetectorExecutor(List(
      new BrightnessDetector,
      new InvertDetector,
      new ScaleDetector
    ))
    val outputs = new OutputsDetectorExecutor(List(
      new ConsoleOutputDetector,
      new FileOutputDetector
    ))
    new ProgramArgsController(sources, tables, filters, outputs)
  }

  test("parse minimal valid args") {
    val ctrl = controller
    val args = List("--image-random", "--table", "paulbourke", "--output-console")

    val res = ctrl.parse(args)
    assert(res.isRight)

    val plan = res.toOption.get
    assert(plan.filters.isEmpty)
    assert(plan.outputs.nonEmpty)
  }

  test("missing image source is error") {
    val ctrl = controller
    val args = List("--table", "paulbourke", "--output-console")

    val res = ctrl.parse(args)
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.MissingImageSource)
  }

  test("unknown argument leads to error") {
    val ctrl = controller
    val args = List("--foo", "bar")

    val res = ctrl.parse(args)
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.UnknownArgument])
  }
}

