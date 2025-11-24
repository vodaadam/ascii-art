package app

import modules.filters.FilterController
import modules.output.OutputController
import modules.ui_handler.UiController

object Main {

  def main(args: Array[String]): Unit = {
    val app = new AsciiArtApplication(
      filterController = new FilterController,
      outputController = new OutputController,
      uiController = new UiController
    )

    val exitCode = app.run(args)
    sys.exit(exitCode)
  }
}
