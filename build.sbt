name := "play-mongo-crud-api"
organization := "com.example"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayScala)

scalaVersion := "2.13.18"

libraryDependencies ++= Seq(
  guice,
  "org.mongodb.scala" %% "mongo-scala-driver" % "5.6.4",
  "com.typesafe.play" %% "play-json" % "2.10.8",
  "org.scalatestplus.play" %% "scalatestplus-play" % "7.0.2" % Test
)

ThisBuild / scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked"
)