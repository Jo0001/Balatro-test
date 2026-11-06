scalaVersion := "3.10.0"

lazy val root = rootProject
  .settings(
    name := "Balatro",
    libraryDependencies ++= Seq(
      "org.scalactic" %% "scalactic" % "3.2.20",
      "org.scalatest" %% "scalatest" % "3.2.20" % "test"
    )
  )
