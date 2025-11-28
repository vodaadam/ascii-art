package filters.dispatchers

import modules.filters.dispatchers.BrightnessDispatcher
import modules.filters.{BrightnessFilter, FilterError}
import modules.image.{GreyPixel, Image, ImageChar, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class BrightnessDispatcherTest extends AnyFunSuite {

  private def greyImage: ImageGrey =
    new ImageGrey(2, 1, Vector(GreyPixel(10), GreyPixel(20)))

  test("handles BrightnessFilter and ImageGrey") {
    val dispatcher = new BrightnessDispatcher
    val filter = new BrightnessFilter(5)
    val img = greyImage

    val result = dispatcher.handle(filter, img)
    assert(result.isRight)
  }

  test("returns InvalidParameterForFilter for wrong image type") {
    val dispatcher = new BrightnessDispatcher
    val filter = new BrightnessFilter(5)
    val img = new ImageChar(1, 1, Vector('x'))

    val result = dispatcher.handle(filter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }

  test("returns InvalidParameterForFilter for wrong filter type") {
    val dispatcher = new BrightnessDispatcher
    val otherFilter = new modules.filters.InvertFilter
    val img = greyImage

    val result = dispatcher.handle(otherFilter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }
}

