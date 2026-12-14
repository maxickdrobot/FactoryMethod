package adapter

import org.openjdk.jmh.annotations.*
import org.openjdk.jmh.infra.Blackhole
import java.util.concurrent.TimeUnit

@State(Scope.Thread)
@BenchmarkMode(Array(Mode.AverageTime))
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 8)
@Fork(2)
class AdapterBenchmark:

  private val oopProvider = new FahrenheitAdapter(new FahrenheitService())

  private val functionalProvider = adaptTemperature(fahrenheitService)

  @Benchmark
  def benchmarkOOP(blackhole: Blackhole): Unit =
    blackhole.consume(oopProvider.getCelsius())

  @Benchmark
  def benchmarkFunctional(blackhole: Blackhole): Unit =
    blackhole.consume(functionalProvider())