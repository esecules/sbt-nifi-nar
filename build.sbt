enablePlugins(SbtPlugin, ScriptedPlugin, BuildInfoPlugin)

lazy val `2.12` = "2.12.20"
lazy val `2.13` = "2.13.6"

organization := "com.github.tonykoval"
name := "sbt-nifi-nar"

homepage := Some(url("https://github.com/tonykoval/sbt-nifi-nar"))
licenses := Seq("Apache 2.0" -> url("http://www.apache.org/licenses/LICENSE-2.0"))
publishMavenStyle := true
Test / publishArtifact := false
pomIncludeRepository := { _ => false }
publishTo := Some(
  if (isSnapshot.value)
    Opts.resolver.sonatypeSnapshots
  else
    Opts.resolver.sonatypeStaging
)
scmInfo := Some(
  ScmInfo(
    url("https://github.com/tonykoval/sbt-nifi-nar"),
    "scm:git:git@github.com/tonykoval/sbt-nifi-nar.git"
  )
)

developers := List(
  Developer("tonykoval", "Anton Koval", "tony@tonykoval.com", url("http://tonykoval.com"))
)

sbtPlugin := true

crossScalaVersions := Seq(`2.12`, `2.13`)

scalaVersion := `2.12`

scriptedBufferLog := false
scriptedLaunchOpts := { scriptedLaunchOpts.value ++
  Seq(
    "-Xmx1024M",
    "-Dplugin.version=" + version.value,
    "-Dplugin.name=" + name.value,
    "--add-opens=java.base/java.util.jar=ALL-UNNAMED"
  )
}

libraryDependencies ++= Seq(
  "org.apache.commons" % "commons-compress" % "1.28.0",
  "io.github.classgraph" % "classgraph" % "4.8.179",
  "org.jsoup" % "jsoup" % "1.22.1"
)

buildInfoKeys := Seq[BuildInfoKey](name, version, scalaVersion, sbtVersion)
buildInfoPackage := "sk.vub.sbt.nifi"

val nifiVersion = "2.7.2"

libraryDependencies ++= Seq(
  "org.apache.nifi" % "nifi-framework-api",
  "org.apache.nifi" % "nifi-framework-nar-utils",
  "org.apache.nifi" % "nifi-commons",
  "org.apache.nifi" % "nifi-nar-utils"
).map(_ % nifiVersion)

libraryDependencies += "org.apache.nifi" % "nifi-api" % "2.5.0"
