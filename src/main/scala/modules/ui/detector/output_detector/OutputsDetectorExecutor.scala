package modules.ui.detector.output_detector

import modules.ui.detector.ArgsDetectorExecutor

final class OutputsDetectorExecutor(
                                     override val detectors: List[OutputDetector]
                                   ) extends ArgsDetectorExecutor[Output]
