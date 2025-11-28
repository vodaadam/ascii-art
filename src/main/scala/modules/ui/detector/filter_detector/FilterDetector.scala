package modules.ui.detector.filter_detector

import modules.filters.Filter
import modules.image.Image
import modules.ui.detector.ArgsDetector

trait FilterDetector
  extends ArgsDetector[Filter[? <: Image]]