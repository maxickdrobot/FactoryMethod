package strategy

trait DeliveryStrategy:
  def calculateCost(weight: Double): Double

class NovaPoshta extends DeliveryStrategy:
  override def calculateCost(weight: Double): Double =
    50 + weight * 10

class Ukrposhta extends DeliveryStrategy:
  override def calculateCost(weight: Double): Double =
    35 + weight * 7

class DeliveryCalculator(private val strategy: DeliveryStrategy):
  def calculate(weight: Double): Double =
    strategy.calculateCost(weight)

@main def strategyOOP(): Unit =
  val calculator = new DeliveryCalculator(new NovaPoshta())

  val cost = calculator.calculate(3.0)

  println(s"Delivery cost: $cost UAH")