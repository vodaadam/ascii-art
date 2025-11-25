package modules.output

import modules.image.{Image, ImageChar}


trait Output {
  /**
   * Performs output operation for the given image.
   *
   * @return Either an OutputError or a successful result value.
   */
  def output(img: ImageChar): Either[OutputError, Unit]
}
