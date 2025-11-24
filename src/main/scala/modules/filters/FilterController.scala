package modules.filters

import modules.conversion.image.{Image, ImageChar, ImageGrey}
import modules.error_reporter.FilterError
import modules.filters.geom_filters.GeomFilter
import modules.filters.tone_filters.ToneFilter

//presunout do traitu 
class FilterController {

  /**
   * Apply a list of ToneFilters in order to a greyscale image.
   * If any filter fails, the whole chain returns that error.
   */
  def applyToneFilters(filters: List[ToneFilter], img: ImageGrey): Either[FilterError, ImageGrey] = {
    filters.foldLeft[Either[FilterError, ImageGrey]](Right(img)) {
      case (Right(currentImg), filter) =>
        filter(currentImg)

      case (left@Left(_), _) =>
        left
    }
  }

  /**
   * Apply a list of GeomFilters in order to an ASCII image.
   * If any filter fails, the whole chain returns that error.
   */
  def applyGeomFilters(filters: List[GeomFilter], img: ImageChar): Either[FilterError, ImageChar] = {
    filters.foldLeft[Either[FilterError, ImageChar]](Right(img)) {
      case (Right(currentImg), filter) =>
        filter(currentImg)

      case (left@Left(_), _) =>
        left
    }
  }

  /**
   * Safely apply a filter to an image.
   * - ToneFilter <-> ImageGrey
   * -GeomFilter <-> ImageChar
   * Any invalid combination returns a FilterError
   */
  def applyFilter(filter: Filter[_, _], img: Image): Either[FilterError, Image] = {
    (filter, img) match {

      // Tone filters work only with greyscale images
      case (tone: ToneFilter, grey: ImageGrey) =>
        tone(grey)

      case (_: ToneFilter, _: ImageChar) =>
        Left(
          FilterError.InvalidDimensions(
            "ToneFilter can be applied only to greyscale images (ImageGrey), but ImageChar was provided."
          )
        )

      // Geometric filters work only with ASCII images
      case (geom: GeomFilter, char: ImageChar) =>
        geom(char)

      case (_: GeomFilter, _: ImageGrey) =>
        Left(
          FilterError.InvalidDimensions(
            "GeomFilter can be applied only to ASCII images (ImageChar), but ImageGrey was provided."
          )
        )

      case _ =>
        Left(
          FilterError.InvalidDimensions(
            "Unsupported filter/image combination."
          )
        )
    }
  }
}
