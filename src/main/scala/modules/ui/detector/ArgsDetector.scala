package modules.ui.detector

import modules.ui.UiError

/**
 * Generic detector of arguments.
 *
 * @tparam Out detected type
 */
trait ArgsDetector[Out] {

  /**
   * Detects value from chunk.
   *
   * @param args argument chunk
   * @return detected value or UI error
   */
  def detect(args: List[String]): Either[UiError, Out]
}
