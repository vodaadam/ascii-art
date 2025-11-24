package modules.ui_handler.detector.filter_detector

import modules.conversion.image.Image
import modules.error_reporter.UiError
import modules.filters.Filter
import modules.filters.geom_filters.ScaleFilter
import modules.filters.tone_filters.{BrightnessFilter, InvertFilter}
import modules.ui_handler.detector.ArgsDetector

class FilterDetector(detectors : ArgsDetector[Filter[_ <: Image, _ <: Image]) extends ArgsDetector[Filter[_ <: Image, _ <: Image]] {
  override def detect(args: List[String]): Either[UiError, Filter[_ <: Image, _ <: Image]] = {
    args.headOption match {
      //jednotlivy casy udelat na tridy
      case Some("invert") if args.size == 1 =>
        Right(new InvertFilter)

      case Some("brightness") =>
        args.lift(1) match {
          case Some(delta) if args.size == 2 =>
            try {
              Right(new BrightnessFilter(delta.toInt))
            } catch {
              case _: NumberFormatException =>
                Left(UiError.InvalidFilterArg)
            }

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "brightness takes exactly one argument (e.g. --brightness 20)"
            ))

          case None =>
            Left(UiError.EmptyFilter(
              "brightness requires integer as an argument (e.g. --brightness 20)"
            ))
        }

      case Some("scale") =>
        args.lift(1) match {
          case Some(value) if args.size == 2 =>
            Right(new ScaleFilter(value.toDouble))

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "scale takes exactly one argument (e.g. --scale 4)"
            ))

          case None =>
            Left(UiError.EmptyFilter(
              "scale requires number as an argument (e.g. --scale 4 or --scale 0.25)"
            ))
        }

      case _ =>
        Left(UiError.InvalidFilterArg)
    }
  }
}
