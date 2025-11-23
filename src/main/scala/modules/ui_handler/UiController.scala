package modules.ui_handler

import modules.RawToken
import modules.ui_handler.detector.*

class UiController {
  val detectors: List[ArgsDetector[_]] =
    List(
      new TableDetector,
      new SourceDetector,
      new FilterDetector,
      new OutputDetector
    )

  def checkInput(): Either[String, Array[RawToken]] = ???
}
