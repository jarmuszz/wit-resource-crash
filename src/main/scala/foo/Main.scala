package dev.fixpoint.foo

import scala.scalajs.wit.annotation.{WitImplementation, WitResourceImport}
import scala.scalajs.wit.Result
import scala.scalajs.wit
import scala.scalajs.wasi

import foo.exports.wasi.cli._

@WitResourceImport("bar:foo/foo", "baz")
trait Baz

@WitImplementation
object Main extends Run {
  override def run(): Result[Unit, Unit] = {
    val arr = Array.empty[Baz] // commenting out this line makes the compiler happy

    //var polArr = Array.empty[wasi.io.poll.Pollable] // the crash happens for any resource
    

    val list = List.empty[Baz] // this compiles just fine
    
    //val arrFromList = list.toArray // this also makes the compiler throw

    val stdout = wasi.cli.stdout.getStdout()
    stdout.write("Made it to the end :)\n".toCharArray().map(_.toByte))
    stdout.close()

    wit.Ok(())
  }
}
