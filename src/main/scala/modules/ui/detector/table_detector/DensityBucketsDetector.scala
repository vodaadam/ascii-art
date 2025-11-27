package modules.ui.detector.table_detector

final class DensityBucketsDetector extends NamedTableDetector("density"){
   override protected def buildTable(): TransformationTable =
      new DensityBucketsDetector
}
