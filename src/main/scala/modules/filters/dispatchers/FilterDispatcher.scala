package modules.filters.dispatchers

import modules.filters.{Filter, FilterError}
import modules.image.Image

/** Dispatches filters to matching image types. */
trait FilterDispatcher {

  /**
   * Tries to apply filter to image.
   *
   * @param filter filter instance
   * @param img    input image
   * @return filtered image or error
   */
  def handle(filter: Filter[?], img: Image): Either[FilterError, Image]
}
