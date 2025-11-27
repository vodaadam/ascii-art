package modules.ui.detector

import modules.ui.UiError

trait ArgsDetector[Out] {
  def detect(args: List[String]): Either[UiError, Out]

}
