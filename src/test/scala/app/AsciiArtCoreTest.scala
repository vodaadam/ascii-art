package app

import modules.app.AsciiArtCore
import modules.conversion.{LinearTable, TransformationTable}
import modules.filters.{BrightnessFilter, Filter}
import modules.image.{GreyPixel, ImageChar, ImageGrey}
import modules.loader.ImageSource
import modules.output.Output
import modules.ui.FilterController
import modules.filters.dispatchers.{BrightnessDispatcher, InvertDispatcher, ScaleDispatcher}
import modules.ui.model.ProgramPlan
import org.scalatest.funsuite.AnyFunSuite

class AsciiArtCoreTest extends AnyFunSuite {

  private class DummySource(greyValue: Int) extends ImageSource {
    override def load() = {
      val pixels = Vector.fill(4)(GreyPixel(greyValue))
      val grey = new ImageGrey(2, 2, pixels)
      Left(new Error("Not used in this simplified test"))
    }
  }

  test("run simple pipeline with random source is not crashing") {
    val filterController = new FilterController(
      Vector(new BrightnessDispatcher, new InvertDispatcher, new ScaleDispatcher)
    )

    // Use RandomImage as in real app
    val src = new modules.loader.RandomImage(2,2,123L)
    val table: TransformationTable = new LinearTable(Vector('a', 'b'))
    val out = new Output {
      override def output(string: String) = Right(())
    }

    val plan = ProgramPlan(
      source = src,
      table = table,
      filters = Vector.empty[Filter[?]],
      outputs = Vector(out)
    )

    val core = AsciiArtCore(filterController)
    val res = core.run(plan)
    assert(res.isRight)
  }
}

