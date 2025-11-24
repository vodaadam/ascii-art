package modules.output

import modules.conversion.image.{Image, ImageChar}
import modules.error_reporter.OutputError

class OutputController {

  /**
   * Execute a single output target.
   *
   * @param output concrete output implementation (file, console, ...)
   * @param img    image to be exported
   * @return       Either OutputError or Unit on success
   */
  def run(output: Output, img: Image): Either[OutputError, Unit] =
    output.output(img)

  /**
   * Execute multiple output targets (e.g., console + file).
   *
   * @param outputs list of outputs to execute
   * @param img     image to be exported
   * @return        list of results in the same order as outputs
   */
  def runAll(outputs: List[Output], img: Image): List[Either[OutputError, Unit]] =
    outputs.map(_.output(img))
}
