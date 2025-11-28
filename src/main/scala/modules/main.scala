package app

import modules.ui.FilterController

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
