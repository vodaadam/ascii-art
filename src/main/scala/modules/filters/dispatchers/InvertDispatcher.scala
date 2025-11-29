package modules.filters.dispatchers

import modules.filters.InvertFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageGrey}

/** Dispatcher for InvertFilter on greyscale images. */
final class InvertDispatcher extends FilterDispatcher {

  /**
   * Applies InvertFilter to ImageGrey if types match.
   *
   * @param filter filter instance
   * @param img    input image
   * @return new ImageGrey or InvalidParameterForFilter
   */
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: InvertFilter, i: ImageGrey) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
