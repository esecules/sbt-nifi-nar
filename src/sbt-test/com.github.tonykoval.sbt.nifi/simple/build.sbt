import sbt.Package.ManifestAttributes

lazy val root = (project in file("."))
  .enablePlugins(NarPlugin)
  .settings(
    name := "nifi-test-bundle",
    scalaVersion := "2.12.20",
    version := "0.1-SNAPSHOT",
    nifiVersion := "2.7.2",

    libraryDependencies ++= Seq(
      "org.apache.nifi" % "nifi-utils",
      "org.apache.nifi" % "nifi-record-serialization-service-api",
    ).map(_ % nifiVersion.value),
    libraryDependencies += "org.apache.nifi" % "nifi-api" % "2.5.0",

    packageOptions := Seq(
      ManifestAttributes(
        ("Custom-Key", "Custom-Value"),
        ("Custom-Key2", "Custom-Value2"),
      ),
        ManifestAttributes(
        ("Custom-Key3", "Custom-Value3")
      )
    )
  )
