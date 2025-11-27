package modules.ui.detector.source_detector

import modules.loader.ImageSource
import modules.ui.detector.{ArgsDetector, ArgsDetectorExecutor}

final class SourcesDetectorExecutor(override val detectors: List[SourceDetector])
  extends ArgsDetectorExecutor[ImageSource]
