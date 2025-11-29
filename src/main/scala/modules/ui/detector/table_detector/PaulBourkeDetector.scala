package modules.ui.detector.table_detector

import modules.conversion.{PaulBourkeTable, TransformationTable}

/** Detects Paul Bourke ASCII table by name. */
final class PaulBourkeDetector
  extends NamedTableDetector("paulbourke") {

  /**
   * Builds PaulBourkeTable.
   *
   * @return new PaulBourkeTable
   */
  override protected def buildTable(): TransformationTable =
    new PaulBourkeTable
}
