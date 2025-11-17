package modules.loader

import modules.loader.decoder.{Decoder, DecoderJpg, DecoderPng}
import modules.RawToken
import modules.error_reporter.LoadError

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

sealed trait SourceKind
object SourceKind {
  final case class FromPath(path: String) extends SourceKind
  final case class Random(seed: Option[Long]) extends SourceKind
}

final case class RandomLimits(minW: Int, maxW: Int, minH: Int, maxH: Int)

// ----- CONTROLLER: stateless funkce -----
object ImageLoadController {

  private val defaultDecoders: Seq[Decoder] =
    Seq(new DecoderPng, new DecoderJpg)
  
  /** Z RawTokenu vyčte přesně JEDEN image zdroj: buď --image "path" nebo --image-random (seed volitelně). */
  def detectSource(tokens: RawToken): Either[LoadError, SourceKind] = ???

  /** Ověří zadání dle zadání (právě jeden --image*). */
  def validate(tokens: RawToken): Either[LoadError, Unit] = ???

  /** Pro SourceKind vyrobí konkrétní ImageSource (Path/Random), včetně validace limitů. */
  def buildSource(
                   src: SourceKind,
                   randomLimits: RandomLimits = RandomLimits(16,128,16,128),
                   bg: (Int,Int,Int) = (255,255,255)               // pozadí pro PNG kompozici
                 ): Either[LoadError, ImageSource] = ???

  /** Načte BufferedImage ze souboru (bez dekódování na náš model). */
  def openBuffered(path: String): Either[LoadError, BufferedImage] = {
    val photo1 = ImageIO.read(new File("photo.jpg"))
    
  } 

  /**
   * Vybere vhodný Decoder:
   * 1) Podle přípony (jpg/jpeg/png/…)
   * 2) Fallback: podle alfy v BufferedImage (hasAlpha → PNG, jinak JPG)
   * (Decodery předává UI/kompozice zvenčí kvůli rozšiřitelnosti.)
   */
  def pickDecoder(): Either[LoadError, Decoder] = ??? 

  /** End-to-end: načti a vrať ImageRgb (Path → openBuffered → pickDecoder → decode; Random → ImageRandom). */
  def loadImage(
                 tokens: RawToken,
               ): Either[LoadError, ImageRgb] = {
    pickDecoder()
  }
  
}
