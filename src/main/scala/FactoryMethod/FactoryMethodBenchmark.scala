
package factorymethod

import org.openjdk.jmh.annotations.*
import org.openjdk.jmh.infra.Blackhole
import java.util.concurrent.TimeUnit

@State(Scope.Thread)
@BenchmarkMode(Array(Mode.AverageTime))
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 8)
@Fork(2)
class FactoryMethodBenchmark:

  private val oopFactory = new PDFCreator()

  private val functionalFactory = () => createPDFDocument()

  @Benchmark
  def benchmarkOOP(blackhole: Blackhole): Unit =
    blackhole.consume(oopFactory.createDocument())

  @Benchmark
  def benchmarkFunctional(blackhole: Blackhole): Unit =
    blackhole.consume(functionalFactory())
