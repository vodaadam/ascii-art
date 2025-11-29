package modules.ui.detector

import modules.ui.UiError

/**
 * Tries multiple detectors in order.
 *
 * @param detectors list of detectors
 */
abstract class ArgsDetectorExecutor[Out](val detectors: List[ArgsDetector[Out]]) extends ArgsDetector[Out] {

  /**
   * Runs detectors and returns first success.
   *
   * @param args argument chunk
   * @return detected value or NotThisDetector
   */
  override def detect(args: List[String]): Either[UiError, Out] =
    detectors
      .iterator
      .map(_.detect(args))
      .collectFirst { case r@Right(_) => r }
      .getOrElse(Left(UiError.NotThisDetector))
}
