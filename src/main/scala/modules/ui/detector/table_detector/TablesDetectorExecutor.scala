package modules.ui.detector.table_detector

import modules.conversion.TransformationTable
import modules.ui.detector.{ArgsDetector, ArgsDetectorExecutor}

final class TablesDetectorExecutor(
                                    detectors: List[ArgsDetector[TransformationTable]]
                                  ) extends ArgsDetectorExecutor[TransformationTable](detectors)
