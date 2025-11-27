package modules.ui.detector.table_detector

import modules.conversion.TransformationTable
import modules.ui.UiError

abstract class NamedTableDetector(val tableName: String) extends TableDetector {

  protected def buildTable(): TransformationTable

  protected def matchWithName(name: String): Either[UiError, TransformationTable] =
    if (name == tableName) Right(buildTable())
    else Left(UiError.NotThisDetector)

  override def detect(args: List[String]): Either[UiError, TransformationTable] = args match {
    case "table" :: name :: Nil =>
      matchWithName(name)

    case _ =>
      Left(UiError.NotThisDetector) 
  }
}
