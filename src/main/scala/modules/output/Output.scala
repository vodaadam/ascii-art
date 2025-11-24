package modules.output

import modules.conversion.image.Image
import modules.error_reporter.OutputError



trait Output {
  /**
   * Performs output operation for the given image.
   *
   * @return Either an OutputError or a successful result value.
   */
  def output(img: Image): Either[OutputError, Unit]
}
