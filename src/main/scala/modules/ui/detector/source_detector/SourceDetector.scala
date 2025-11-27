package modules.ui.detector.source_detector

import modules.loader.{FromFile, ImageSource, RandomImage}
import modules.ui.UiError
import modules.ui.detector.ArgsDetector

trait SourceDetector extends ArgsDetector[ImageSource]