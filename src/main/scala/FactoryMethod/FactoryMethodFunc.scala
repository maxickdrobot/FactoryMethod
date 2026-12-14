package factorymethod

type FunctionalDocument = () => Int

def createPDFDocument(): FunctionalDocument = () => 1

def createWordDocument(): FunctionalDocument = () => 2

def exportFunctionalDocument(createDocument: () => FunctionalDocument): Int =
  val document = createDocument()
  document()

@main def factoryMethodFunctional(): Unit =
  println(exportFunctionalDocument(() => createPDFDocument()))
