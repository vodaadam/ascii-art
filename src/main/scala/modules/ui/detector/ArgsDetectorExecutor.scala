package modules.ui.detector

import modules.ui.UiError

abstract class ArgsDetectorExecutor[Out](val detectors: List[ArgsDetector[Out]]) extends ArgsDetector[Out] {
  override def detect(args: List[String]): Either[UiError, Out] =
    detectors
      .iterator
      .map(_.detect(args))
      .collectFirst { case r@Right(_) => r }
      .getOrElse(Left(UiError.NotThisDetector))
}
