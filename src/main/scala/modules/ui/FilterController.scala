package modules.ui

import modules.filters.dispatchers.*
import modules.filters.{Filter, FilterError}
import modules.image.Image

final class FilterController(val dispatchers: Vector[FilterDispatcher[_, _]]) {

  /**
   * Will try to apply filter to the given image in every dispatcher.
   * If none succeed, returns InvalidParameterForFilter error.
   */
  def applyFilter(filter: Filter[_], img: Image): Either[FilterError, Image] = {
    dispatchers
      .iterator
      .map(_.handle(filter, img))
      .collectFirst { case r@Right(_) => r }
      .getOrElse(Left(FilterError.InvalidParameterForFilter))
  }
}

