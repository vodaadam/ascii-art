package filters.dispatchers

import modules.filters.dispatchers.ScaleDispatcher
import modules.filters.{FilterError, ScaleFilter}
import modules.image.{ImageChar, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class ScaleDispatcherTest extends AnyFunSuite {

  test("handles ScaleFilter and ImageChar") {
    val dispatcher = new ScaleDispatcher
    val filter = new ScaleFilter(2.0)
    val img = new ImageChar(1, 1, Vector('x'))

    val result = dispatcher.handle(filter, img)
    assert(result.isRight)
  }

  test("wrong image type returns InvalidParameterForFilter") {
    val dispatcher = new ScaleDispatcher
    val filter = new ScaleFilter(2.0)
    val img = new ImageGrey(1, 1, Vector(modules.image.GreyPixel(10)))

    val result = dispatcher.handle(filter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }

  test("wrong filter type returns InvalidParameterForFilter") {
    val dispatcher = new ScaleDispatcher
    val img = new ImageChar(1, 1, Vector('x'))
    val otherFilter = new modules.filters.BrightnessFilter(10)

    val result = dispatcher.handle(otherFilter, img)
    assert(result == Left(FilterError.InvalidParameterForFilter))
  }
}

