package modules.filters.dispatchers

import modules.filters.{Filter, FilterError}
import modules.image.Image


trait FilterDispatcher[F <: Filter[I],I <: Image] {
  def handle(filter: Filter[_], img: Image): Either[FilterError, Image] ={
      (filter, img) match {
        case (f: F, i: I) =>
          f.apply(i)
        case _ =>
          Left(FilterError.InvalidParameterForFilter)
      }
    }
}