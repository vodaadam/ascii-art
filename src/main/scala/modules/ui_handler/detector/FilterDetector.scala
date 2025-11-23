package modules.ui_handler.detector

import modules.conversion.image.Image
import modules.error_reporter.UiError
import modules.filters.{BrightnessFilter, Filter, InvertFilter, ScaleFilter}
import modules.ui_handler.detector.ArgsDetector

object FilterDetector extends ArgsDetector[Filter[_ <: Image, _ <: Image]] {
  override def detect(args: List[String]): Either[UiError, Filter[_ <: Image, _ <: Image]] = {
    args.headOption match {
      case Some("--invert") if args.size == 1 =>
        Right(new InvertFilter)

      case Some("--brightness") =>
        args.lift(1) match {
          case Some(delta) if args.size == 2 =>
            Right(new BrightnessFilter(delta.toInt))

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "--brightness takes exactly one argument (e.g. --brightness 20)"
            ))

          case None =>
            Left(UiError.EmptyFilter(
              "--brightness requires integer as an argument (e.g. --brightness 20)"
            ))
        }

      case Some("--scale") =>
        args.lift(1) match {
          case Some(value) if args.size == 2 =>
            Right(new ScaleFilter(value.toDouble))

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "--scale takes exactly one argument (e.g. --scale 4)"
            ))

          case None =>
            Left(UiError.EmptyFilter(
              "--scale requires number as an argument (e.g. --scale 4 or --scale 0.25)"
            ))
        }

      case _ =>
        Left(UiError.InvalidFilterArg)
    }
  }
}
