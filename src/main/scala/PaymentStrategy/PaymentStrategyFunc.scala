package strategy

type FunctionalDeliveryStrategy = Double => Double

def novaPoshta: FunctionalDeliveryStrategy  =
  weight => 50 + weight * 10

def ukrposhta: FunctionalDeliveryStrategy  =
  weight => 35 + weight * 7

def calculateDelivery(weight: Double, strategy: FunctionalDeliveryStrategy ): Double =
  strategy(weight)

@main def strategyFunctional(): Unit =
  val cost = calculateDelivery(3.0, novaPoshta)

  println(s"Delivery cost: $cost UAH")