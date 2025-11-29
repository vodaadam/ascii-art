package modules.conversion.converters

/**
 * Generic converter interface.
 *
 * @tparam S source type
 * @tparam T target type
 */
trait Converter[S, T] {

  /**
   * Converts source to target.
   *
   * @param source input value
   * @return converted value
   */
  def convert(source: S): T
}
