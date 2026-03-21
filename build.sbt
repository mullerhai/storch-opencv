import sbt.*
import Keys.*
import sbt.Def.settings

import scala.collection.Seq
//import scala.collection.immutable.Seq

//lazy val root = project
//  .enablePlugins(NoPublishPlugin)
//  .in(file("."))
////  .aggregate(core, vision, examples, docs)
//  .settings(
//    javaCppVersion := (ThisBuild / javaCppVersion).value,
////    csrCacheDirectory := file("D:\\coursier"),
//  )

ThisBuild / tlBaseVersion := "0.0.1" // your current series x.y
//ThisBuild / CoursierCache := file("D:\\coursier")
ThisBuild / organization := "io.github.mullerhai" //"dev.storch"
ThisBuild / organizationName := "storch.dev"
ThisBuild / startYear := Some(2024)
ThisBuild / licenses := Seq(License.Apache2)
ThisBuild / developers := List(
  // your GitHub handle and name
  tlGitHubDev("mullerhai", "mullerhai")
)
ThisBuild / version := "0.0.1"

ThisBuild / scalaVersion := "3.8.2"
ThisBuild / javacOptions ++= Seq("-source", "21", "-target", "21")
ThisBuild / scalacOptions ++= Seq("-release", "21")
ThisBuild / tlSonatypeUseLegacyHost := false

import xerial.sbt.Sonatype.sonatypeCentralHost
ThisBuild / sonatypeCredentialHost := sonatypeCentralHost

import ReleaseTransformations._
releaseProcess := Seq[ReleaseStep](
  checkSnapshotDependencies,
  inquireVersions,
  runClean,
  runTest,
  setReleaseVersion,
  commitReleaseVersion,
  tagRelease,
  releaseStepCommandAndRemaining("+publishSigned"),
  releaseStepCommandAndRemaining("sonatypeBundleRelease"),
  setNextVersion,
  commitNextVersion,
  pushChanges,
)



//ThisBuild / tlSitePublishBranch := Some("main")

ThisBuild / apiURL := Some(new URL("https://storch.dev/api/"))
ThisBuild / tlSonatypeUseLegacyHost := false

// publish website from this branch
ThisBuild / tlSitePublishBranch := Some("main")
ThisBuild / homepage := Some(new URL("https://storch.dev/api/"))
ThisBuild / scmInfo := Some( ScmInfo( url( "https://github.com/mullerhai/storch-opencv" ), "scm:git:https://github.com/mullerhai/storch-opencv.git" ) )

// https://mvnrepository.com/artifact/org.scala-lang.modules/scala-xml
libraryDependencies += "org.scala-lang.modules" %% "scala-xml" % "2.4.0"
// https://mvnrepository.com/artifact/commons-io/commons-io
libraryDependencies += "commons-io" % "commons-io" % "2.20.0"
// https://mvnrepository.com/artifact/org.apache.commons/commons-math3
libraryDependencies += "org.apache.commons" % "commons-math3" % "3.6.1"
// https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-engine
libraryDependencies += "org.junit.jupiter" % "junit-jupiter-engine" % "5.10.0" % Test   // "6.0.0-M2"
// https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api
libraryDependencies += "org.junit.jupiter" % "junit-jupiter-api" % "5.10.0"  % Test

ThisBuild  / assemblyMergeStrategy := {
  case v if v.contains("module-info.class")   => MergeStrategy.discard
  case v if v.contains("UnusedStub")          => MergeStrategy.first
  case v if v.contains("aopalliance")         => MergeStrategy.first
  case v if v.contains("inject")              => MergeStrategy.first
  case v if v.contains("jline")               => MergeStrategy.discard
  case v if v.contains("scala-asm")           => MergeStrategy.discard
  case v if v.contains("asm")                 => MergeStrategy.discard
  case v if v.contains("scala-compiler")      => MergeStrategy.deduplicate
  case v if v.contains("reflect-config.json") => MergeStrategy.discard
  case v if v.contains("jni-config.json")     => MergeStrategy.discard
  case v if v.contains("git.properties")      => MergeStrategy.discard
  case v if v.contains("reflect.properties")      => MergeStrategy.discard
  case v if v.contains("compiler.properties")      => MergeStrategy.discard
  case v if v.contains("scala-collection-compat.properties")      => MergeStrategy.discard
  case x =>
    val oldStrategy = (assembly / assemblyMergeStrategy).value
    oldStrategy(x)
}

lazy val root = (project in file("."))
  .settings(
    name := "storch-opencv"
  )
libraryDependencies += "org.bytedeco" % "javacv" % "1.5.13"  //classifier "windows-x86_64"
// https://mvnrepository.com/artifact/org.imagemagick/imagemagick-distribution
//libraryDependencies += "org.imagemagick" % "imagemagick-distribution" % "7.1.0-16-ci-11"
// https://mvnrepository.com/artifact/org.bytedeco/opencv
// Source: https://mvnrepository.com/artifact/org.bytedeco/opencv
libraryDependencies += "org.bytedeco" % "opencv" % "4.13.0-1.5.13"
//libraryDependencies += "org.bytedeco" % "opencv" % "4.11.0-1.5.12" classifier "windows-x86_64"
// https://mvnrepository.com/artifact/org.bytedeco/opencv-platform
libraryDependencies += "org.bytedeco" % "opencv-platform" % "4.13.0-1.5.13"
// https://mvnrepository.com/artifact/org.bytedeco/ffmpeg
//libraryDependencies += "org.bytedeco" % "ffmpeg" % "7.1.1-1.5.12" classifier "windows-x86_64"
//// https://mvnrepository.com/artifact/org.bytedeco/ffmpeg-platform
//libraryDependencies += "org.bytedeco" % "ffmpeg-platform" % "7.1.1-1.5.12"
// https://mvnrepository.com/artifact/com.google.guava/guava
libraryDependencies += "com.google.guava" % "guava" % "33.4.8-jre"
// https://mvnrepository.com/artifact/org.scalatest/scalatest
libraryDependencies += "org.scalatest" %% "scalatest" % "3.3.0-alpha.1" % Test