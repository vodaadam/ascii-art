package modules.ui.detector.output_detector

import modules.output.Output
import modules.ui.detector.ArgsDetectorExecutor

/**
 * Runs multiple output detectors.
 *
 * @param detectors output detectors
 */
final class OutputsDetectorExecutor(
                                     detectors: List[OutputDetector]
                                   ) extends ArgsDetectorExecutor[Output](detectors)
