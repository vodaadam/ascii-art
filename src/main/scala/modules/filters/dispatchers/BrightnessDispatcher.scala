package modules.filters.dispatchers

import modules.filters.BrightnessFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageGrey}

final class BrightnessDispatcher extends FilterDispatcher {
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: BrightnessFilter, i: ImageGrey) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
