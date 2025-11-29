package modules.ui.detector.filter_detector

import modules.filters.Filter
import modules.image.Image
import modules.ui.detector.ArgsDetector

/**
 * Detector for filter definitions.
 */
trait FilterDetector
  extends ArgsDetector[Filter[? <: Image]]
