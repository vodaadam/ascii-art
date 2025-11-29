package modules.filters.dispatchers

import modules.filters.BrightnessFilter
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageGrey}

/** Dispatcher for BrightnessFilter on greyscale images. */
final class BrightnessDispatcher extends FilterDispatcher {

  /**
   * Applies BrightnessFilter to ImageGrey if types match.
   *
   * @param filter filter instance
   * @param img    input image
   * @return new ImageGrey or InvalidParameterForFilter
   */
  override def handle(filter: Filter[?], img: Image): Either[FilterError, Image] =
    (filter, img) match {
      case (f: BrightnessFilter, i: ImageGrey) =>
        f.apply(i)
      case _ =>
        Left(FilterError.InvalidParameterForFilter)
    }
}
