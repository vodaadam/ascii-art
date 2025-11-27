package modules.ui.detector.table_detector

import modules.conversion.PaulBourkeTable
import modules.ui.UiError

final class PaulBourkeDetector
  extends NamedTableDetector("paulbourke") {

  override protected def buildTable(): TransformationTable =
    new PaulBourkeTable
}
