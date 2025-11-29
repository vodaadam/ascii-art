package modules.ui.detector.filter_detector

import modules.filters.Filter
import modules.image.Image
import modules.ui.detector.ArgsDetectorExecutor

/**
 * Runs multiple filter detectors.
 *
 * @param detectors filter detectors
 */
final class FiltersDetectorExecutor(
                                     detectors: List[FilterDetector]
                                   ) extends ArgsDetectorExecutor[Filter[? <: Image]](detectors)
