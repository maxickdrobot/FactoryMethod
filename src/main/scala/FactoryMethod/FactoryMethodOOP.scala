package factorymethod

trait Document:
  def save(): Int

class PDFDocument extends Document:
  override def save(): Int = 1

class WordDocument extends Document:
  override def save(): Int = 2

abstract class DocumentCreator:
  def createDocument(): Document

  def exportDocument(): Int =
    val document = createDocument()
    document.save()

class PDFCreator extends DocumentCreator:
  override def createDocument(): Document =
    new PDFDocument()

class WordCreator extends DocumentCreator:
  override def createDocument(): Document =
    new WordDocument()

@main def factoryMethodOOP(): Unit =
  val creator: DocumentCreator = new PDFCreator()
  println(creator.exportDocument())
