package modules.ui.detector.table_detector

import modules.conversion.{DensityBucketsTable, TransformationTable}

/** Detects density buckets table by name. */
final class DensityBucketsDetector extends NamedTableDetector("density") {

  /**
   * Builds density buckets table.
   *
   * @return new DensityBucketsTable
   */
  override protected def buildTable(): TransformationTable =
    new DensityBucketsTable
}
