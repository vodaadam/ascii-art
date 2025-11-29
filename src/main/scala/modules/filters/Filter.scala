package modules.filters

import modules.image.Image

/**
 * Base filter interface.
 *
 * @tparam I image subtype
 */
trait Filter[I <: Image] {

  /**
   * Applies filter to image.
   *
   * @param img input image
   * @return filtered image or error
   */
  def apply(img: I): Either[FilterError, I]
}
