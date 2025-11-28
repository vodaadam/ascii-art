package modules.ui.detector.filter_detector

import modules.filters.ScaleFilter
import modules.ui.UiError
import scala.util.Try

final class ScaleDetector extends FilterDetector {
  override def detect(args: List[String]): Either[UiError, ScaleFilter] = {
    args match {

      case "scale" :: value :: Nil =>
        Try(value.toDouble).toOption match {
          case Some(factor) =>
            try {
              val filter = new ScaleFilter(args(1).toDouble)
              Right(filter)
            }
            catch {
              case _: NumberFormatException =>
                Left(UiError.InvalidFilterArg("Invalid scale factor. Scale factor cannot be:" + args(1)))
            }

          case None =>
            Left(UiError.InvalidFilterArg(s"--scale requires a numeric factor, got '$value'"))
        }

      case "scale" :: _ =>
        Left(UiError.InvalidFilterArg("--scale must have exactly one numeric factor"))

      case _ =>
        Left(UiError.NotThisDetector)
    }
  }
}