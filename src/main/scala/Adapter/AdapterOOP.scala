package adapter

trait TemperatureProvider:
  def getCelsius(): Double

class FahrenheitService:
  def getFahrenheit(): Double = 68.0

class FahrenheitAdapter(private val service: FahrenheitService) extends TemperatureProvider:
  override def getCelsius(): Double = (service.getFahrenheit() - 32) * 5 / 9

@main def adapterOOP(): Unit =
  val provider = new FahrenheitAdapter(new FahrenheitService())
  val temperature = provider.getCelsius()
  println(s"Temperature: $temperature C")