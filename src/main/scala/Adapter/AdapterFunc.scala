package adapter

type FahrenheitSource = () => Double
type CelsiusProvider = () => Double

def adaptTemperature(source: FahrenheitSource): CelsiusProvider = () => (source() - 32) * 5 / 9

def fahrenheitService: FahrenheitSource = () => 68.0

@main def adapterFunctional(): Unit =
  val provider = adaptTemperature(fahrenheitService)
  val temperature = provider()

  println(s"Temperature: $temperature C")