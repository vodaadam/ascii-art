package modules.filters.dispatchers

import modules.filters.InvertFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageGrey}

final class InvertDispatcher extends FilterDispatcher {
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: InvertFilter, i: ImageGrey) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
