package modules.ui.detector.table_detector

import modules.conversion.{PaulBourkeTable, TransformationTable,DensityBucketsTable,LinearTable}
import modules.ui.UiError
import modules.ui.detector.ArgsDetector

trait TableDetector
  extends ArgsDetector[TransformationTable] 
