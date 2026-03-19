resolvers += "Sonatype Central Snapshots" at "https://central.sonatype.com/repository/maven-snapshots/"

enablePlugins(ScalaJSPlugin)

scalacOptions += "-Xsource:3"

name := "foo"
version := "0.1.0-SNAPSHOT"
scalaVersion := "2.13.18"
organization := "dev.fixpoint"
moduleName := "foo"

scalaJSWitDirectory := file("wit")
scalaJSWitWorld := Some("foo")
scalaJSWitPackage := Some("foo")

scalaJSLinkerConfig := {
  val witDir = scalaJSWitDirectory.value
  val witWorld = scalaJSWitWorld.value
  scalaJSLinkerConfig.value
   .withPrettyPrint(true)
   .withExperimentalUseWebAssembly(true)
   .withModuleKind(ModuleKind.WasmComponent)
   .withWasmFeatures { prevFeatures =>
     prevFeatures
       .withWitDirectory(Some(witDir.getAbsolutePath))
       .withWitWorld(Some("foo"))
    }
}
