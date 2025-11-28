package ui

import modules.conversion.{LinearTable, TransformationTable}
import modules.loader.{ImageSource, RandomImage}
import modules.output.ConsoleOutput
import modules.ui.{ProgramPlanBuilder, UiError}
import modules.ui.model.UiCommand.*
import org.scalatest.funsuite.AnyFunSuite

class ProgramPlanBuilderTest extends AnyFunSuite {

  test("builds ProgramPlan with single source, table and output") {
    val src: ImageSource = new RandomImage(1,1,1L)
    val table: TransformationTable = new LinearTable(Vector('a','b'))
    val out = new ConsoleOutput

    val cmds = List(
      UseSource(src),
      UseTable(table),
      AddOutput(out)
    )

    val res = ProgramPlanBuilder.fromCommands(cmds)
    assert(res.isRight)
  }

  test("missing image source is error") {
    val table: TransformationTable = new LinearTable(Vector('a'))
    val out = new ConsoleOutput

    val cmds = List(
      UseTable(table),
      AddOutput(out)
    )

    val res = ProgramPlanBuilder.fromCommands(cmds)
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.MissingImageSource)
  }

  test("multiple image sources is error") {
    val src1: ImageSource = new RandomImage(1,1,1L)
    val src2: ImageSource = new RandomImage(2,2,2L)
    val table: TransformationTable = new LinearTable(Vector('a'))
    val out = new ConsoleOutput

    val cmds = List(
      UseSource(src1),
      UseSource(src2),
      UseTable(table),
      AddOutput(out)
    )

    val res = ProgramPlanBuilder.fromCommands(cmds)
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.MultipleImageSources)
  }
}

