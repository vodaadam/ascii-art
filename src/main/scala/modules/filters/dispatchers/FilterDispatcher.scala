package modules.filters.dispatchers

import modules.filters.{Filter, FilterError}
import modules.image.Image

trait FilterDispatcher {
  def handle(filter: Filter[?], img: Image): Either[FilterError, Image]
}
