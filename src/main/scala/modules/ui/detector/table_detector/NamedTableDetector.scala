package modules.ui.detector.table_detector

import modules.conversion.TransformationTable
import modules.ui.UiError

/**
 * Base detector for named tables.
 *
 * @param tableName expected table name
 */
abstract class NamedTableDetector(val tableName: String) extends TableDetector {

  /**
   * Builds concrete table.
   *
   * @return transformation table instance
   */
  protected def buildTable(): TransformationTable

  /**
   * Matches given name with tableName.
   *
   * @param name table name
   * @return table or NotThisDetector
   */
  protected def matchWithName(name: String): Either[UiError, TransformationTable] =
    if (name == tableName) Right(buildTable())
    else Left(UiError.NotThisDetector)

  /**
   * Parses table definition.
   *
   * @param args argument chunk
   * @return table or UI error
   */
  override def detect(args: List[String]): Either[UiError, TransformationTable] = args match {
    case "table" :: name :: Nil =>
      matchWithName(name)

    case _ =>
      Left(UiError.NotThisDetector)
  }
}
