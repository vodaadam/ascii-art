package modules.filters.dispatchers

import modules.filters.ScaleFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageChar}

/** Dispatcher for ScaleFilter on ASCII images. */
final class ScaleDispatcher extends FilterDispatcher {

  /**
   * Applies ScaleFilter to ImageChar if types match.
   *
   * @param filter filter instance
   * @param img    input image
   * @return new ImageChar or InvalidParameterForFilter
   */
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: ScaleFilter, i: ImageChar) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
