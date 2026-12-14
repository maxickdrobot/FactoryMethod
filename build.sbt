ThisBuild / scalaVersion := "3.10.1"

lazy val root = (project in file("."))
  .enablePlugins(JmhPlugin)