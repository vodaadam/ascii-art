package modules.ui.detector.table_detector

import modules.conversion.{LinearTable, TransformationTable}
import modules.ui.UiError

final class CustomTableDetector extends TableDetector {
  override def detect(args: List[String]): Either[UiError, TransformationTable] =
    args match {
      case "custom-table" :: table :: Nil =>
        Right(new LinearTable(table.toVector))

      case "custom-table" :: _ =>
        Left(UiError.InvalidTableArg("--custom-table must have exactly one argument"))

      case _ =>
        Left(UiError.NotThisDetector)
    }

}
