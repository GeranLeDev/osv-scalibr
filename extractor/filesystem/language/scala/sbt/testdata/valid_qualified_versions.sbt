val nettyVersion = "4.1.100.Final"
val zioVersion   = "2.0.0-RC6"

libraryDependencies += "com.google.guava" % "guava" % "31.1-jre"
libraryDependencies += "io.netty" % "netty-handler" % nettyVersion
libraryDependencies += "org.example" % "dynamic" % "1.2.+"
libraryDependencies += "org.example" % "range" % "[3.4,)"

libraryDependencies ++= Seq(
  "com.typesafe.slick" %% "slick" % "3.5.0-M4",
  "dev.zio" %% "zio" % zioVersion,
  "org.example" % "build-metadata" % "1.0.0+3-1a2b3c4d",
  "org.example" % "latest" % "latest.integration"
)
