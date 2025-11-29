package modules.conversion

/**
 * Bucket for grey interval.
 *
 * @param start start of interval (inclusive)
 * @param end   end of interval (exclusive)
 * @param value mapped character
 */
final case class Bucket(start: Int, end: Int, value: Char)
