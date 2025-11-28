package ui

import modules.filters.{BrightnessFilter, FilterError}
import modules.filters.dispatchers.{BrightnessDispatcher, InvertDispatcher, ScaleDispatcher}
import modules.image.{GreyPixel, ImageChar, ImageGrey}
import modules.ui.FilterController
import org.scalatest.funsuite.AnyFunSuite

class FilterControllerTest extends AnyFunSuite {

  test("applies correct dispatcher") {
    val controller = new FilterController(
      Vector(new BrightnessDispatcher, new InvertDispatcher, new ScaleDispatcher)
    )

    val img = new ImageGrey(1, 1, Vector(GreyPixel(10)))
    val filter = new BrightnessFilter(5)

    val res = controller.applyFilter(filter, img)
    assert(res.isRight)
  }

  test("returns InvalidParameterForFilter when no dispatcher matches") {
    val controller = new FilterController(Vector(new ScaleDispatcher))
    val img = new ImageGrey(1, 1, Vector(GreyPixel(10)))
    val filter = new BrightnessFilter(5)

    val res = controller.applyFilter(filter, img)
    assert(res == Left(FilterError.InvalidParameterForFilter))
  }
}

