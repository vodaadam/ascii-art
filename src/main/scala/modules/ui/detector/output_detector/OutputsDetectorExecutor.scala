package modules.ui.detector.output_detector

import modules.output.Output
import modules.ui.detector.ArgsDetectorExecutor

final class OutputsDetectorExecutor(
                                     detectors: List[OutputDetector]
                                   ) extends ArgsDetectorExecutor[Output](detectors)
