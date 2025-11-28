package modules.ui.detector.table_detector

import modules.conversion.{DensityBucketsTable, TransformationTable}

final class DensityBucketsDetector extends NamedTableDetector("density") {
  override protected def buildTable(): TransformationTable =
    new DensityBucketsTable
}
