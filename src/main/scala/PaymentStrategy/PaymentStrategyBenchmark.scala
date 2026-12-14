package strategy

import org.openjdk.jmh.annotations.*
import org.openjdk.jmh.infra.Blackhole
import java.util.concurrent.TimeUnit

@State(Scope.Thread)
@BenchmarkMode(Array(Mode.AverageTime))
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 8)
@Fork(2)
class PaymentStrategyBenchmark:

  private val oopStratagy = new DeliveryCalculator(new NovaPoshta())

  @Benchmark
  def benchmarkOOP(blackhole: Blackhole): Unit =
    blackhole.consume(oopStratagy.calculate(3.0))

  @Benchmark
  def benchmarkFunctional(blackhole: Blackhole): Unit =
    blackhole.consume(calculateDelivery(3.0, novaPoshta))
