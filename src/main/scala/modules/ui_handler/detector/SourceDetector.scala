package modules.ui_handler.detector

import modules.error_reporter.UiError
import modules.loader.source.{FromFile, ImageSource, RandomImage}
import modules.ui_handler.detector.ArgsDetector

object SourceDetector extends ArgsDetector[ImageSource] {
  override def detect(args: List[String]): Either[UiError, ImageSource] = {
    args.headOption match {
      case Some("--image-random") if args.size == 1 =>
        Right(RandomImage())

      case Some("--image") =>
        args.lift(1) match {
          case Some(path) if args.size == 2 => Right(FromFile(path))

          case Some(_) => Left(UiError.InvalidNumberOfArguments(
            "--image takes exactly one argument (e.g. --image rocket.jpg)"
          ))

          case None => Left(UiError.EmptySource(
            "--image requires an image name as argument (e.g. --image rocket.jpg)"
          ))
        }

      case _ =>
        Left(UiError.InvalidImageArg)
    }
  }
}
