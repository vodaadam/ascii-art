package modules.ui.detector.source_detector

import modules.loader.ImageSource
import modules.ui.detector.{ArgsDetector, ArgsDetectorExecutor}

/**
 * Runs multiple source detectors.
 *
 * @param detectors source detectors
 */
final class SourcesDetectorExecutor(detectors: List[SourceDetector])
  extends ArgsDetectorExecutor[ImageSource](detectors)
