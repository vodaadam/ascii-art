package modules.ui.detector.filter_detector

import modules.filters.Filter
import modules.image.Image
import modules.ui.detector.{ArgsDetectorExecutor, FilterDetector}

final class FiltersDetectorExecutor(
                                     override val detectors: List[FilterDetector]
                                   ) extends ArgsDetectorExecutor[Filter[_ <: Image, _ <: Image]]
