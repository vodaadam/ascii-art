package modules.conversion.converters

trait Converter[S, T] {
  def convert(source: S): T
}