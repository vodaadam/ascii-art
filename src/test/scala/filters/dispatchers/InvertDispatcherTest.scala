package filters.dispatchers

import modules.filters.dispatchers.InvertDispatcher
import modules.filters.{FilterError, InvertFilter}
import modules.image.{GreyPixel, ImageChar, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class InvertDispatcherTest extends AnyFunSuite {

  private def greyImage: ImageGrey =
    new ImageGrey(2, 1, Vector(GreyPixel(10), GreyPixel(20)))

  test("handles InvertFilter and ImageGrey") {
    val dispatcher = new InvertDispatcher
    val filter = new InvertFilter
    val img = greyImage

    val result = dispatcher.handle(filter, img)
    assert(result.isRight)
  }

  test("wrong image type returns InvalidParameterForFilter") {
    val dispatcher = new InvertDispatcher
    val filter = new InvertFilter
    val img = new ImageChar(1, 1, Vector('x'))

    val result = dispatcher.handle(filter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }

  test("wrong filter type returns InvalidParameterForFilter") {
    val dispatcher = new InvertDispatcher
    val img = greyImage
    val otherFilter = new modules.filters.BrightnessFilter(10)

    val result = dispatcher.handle(otherFilter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }
}

