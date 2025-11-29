package modules.ui.detector.table_detector

import modules.conversion.TransformationTable
import modules.ui.detector.{ArgsDetector, ArgsDetectorExecutor}

/**
 * Runs multiple table detectors.
 *
 * @param detectors table detectors
 */
final class TablesDetectorExecutor(
                                    detectors: List[ArgsDetector[TransformationTable]]
                                  ) extends ArgsDetectorExecutor[TransformationTable](detectors)
