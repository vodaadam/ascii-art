package modules.filters

import modules.filters.dispatchers._
import modules.image.Image

class FilterController {

  /**
   * Vector of known filter dispatchers.
   */
  private val dispatchers: Vector[FilterDispatcher[_, _]] = Vector(
    new BrightnessDispatcher,
    new InvertDispatcher,
    new ScaleDispatcher
  )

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
}
