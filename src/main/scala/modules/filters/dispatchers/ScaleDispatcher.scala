package modules.filters.dispatchers

import modules.filters.ScaleFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageChar}

final class ScaleDispatcher extends FilterDispatcher {
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: ScaleFilter, i: ImageChar) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
