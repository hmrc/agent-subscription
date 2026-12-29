import sbt.*

object AppDependencies {

  private val bootstrapVer: String = "10.10.0"
  private val mongoVer: String = "2.15.0"

  lazy val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"        %% "bootstrap-backend-play-30" % bootstrapVer,
    "uk.gov.hmrc"        %% "agent-mtd-identifiers"     % "2.2.0",
    "uk.gov.hmrc.mongo"  %% "hmrc-mongo-play-30"        % mongoVer,
    "uk.gov.hmrc"        %% "crypto-json-play-30"       % "8.4.0",
    // Scala reads the Mongo driver nullability annotations at compile time.
    "com.google.code.findbugs" % "jsr305" % "3.0.2" % Provided
  )
  
  lazy val test: Seq[ModuleID] = Seq(
    "org.scalatestplus.play" %% "scalatestplus-play"      % "7.0.2"       % Test,
    "uk.gov.hmrc.mongo"      %% "hmrc-mongo-test-play-30" % mongoVer      % Test,
    "uk.gov.hmrc"            %% "bootstrap-test-play-30"  % bootstrapVer  % Test
  )
}
