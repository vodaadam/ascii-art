package modules.ui

import modules.filters.dispatchers.*
import modules.filters.{Filter, FilterError}
import modules.image.Image

/**
 * Applies filters using dispatchers.
 *
 * @param dispatchers filter dispatchers list
 */
final class FilterController(val dispatchers: Vector[FilterDispatcher]) {

  /**
   * Tries all dispatchers for filter.
   *
   * @param filter filter instance
   * @param img    input image
   * @return filtered image or error
   */
  def applyFilter(filter: Filter[?], img: Image): Either[FilterError, Image] = {
    dispatchers
      .iterator
      .map(_.handle(filter, img))
      .collectFirst { case r@Right(_) => r }
      .getOrElse(Left(FilterError.InvalidParameterForFilter))
  }
}
