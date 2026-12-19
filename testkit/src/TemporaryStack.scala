package org.ukiba.ko_pulumi.testkit

import com.pulumi.Context
import com.pulumi.automation.{CommandRunOptions, ConfigValue, LocalPulumiCommand, LocalWorkspace, LocalWorkspaceOptions}

import scala.jdk.CollectionConverters.*
import scala.jdk.FunctionConverters.*
import scala.util.Using
import java.nio.file.{Files, Path}
import java.util.Comparator

object TemporaryStack:
  /**
   * Runs `pulumi up` on `program`, passes `body` the stack outputs, and runs `pulumi destroy`
   * when `body` returns or throws.
   * The stack's project, state and credentials are in a temporary directory,
   * so the `pulumi` on PATH needs no login and does not use an existing one.
   *
   * `program` can export only strings: `up` throws on an output of another type, since
   * pulumi-java 1.40.7 reads the outputs as a `Map<String, String>` (`LocalWorkspace.getStackOutputs`).
   *
   * @param environment variables for `pulumi` and the provider plugins, added to those of this JVM
   * @param config      stack configuration, e.g. `aws:region`
   */
  def use[A](projectName: String, environment: Map[String, String], config: Map[String, String])
      (program: Context => Unit)(body: Map[String, String] => A): A =
    val tempDir = Files.createTempDirectory("ko_pulumi-stack-").nn
    guarantee(deleteRecursively(tempDir)):
      def subdirectory(name: String) = Files.createDirectory(tempDir.resolve(name)).nn
      val projectDir = subdirectory("project")
      val pulumiEnvironment = (environment ++ Map(
        "PULUMI_BACKEND_URL"       -> subdirectory("state").toUri.toString,
        "PULUMI_CONFIG_PASSPHRASE" -> "",  // the passphrase that would encrypt the stack's secrets
        // without these two, `pulumi` reads the user's saved logins and runs their credential helper
        "PULUMI_CREDENTIALS_PATH"  -> subdirectory("credentials").toString,
        "PULUMI_CREDENTIAL_HELPER" -> "none",
      )).asJava
      val pulumi = LocalPulumiCommand.create()
      val options = LocalWorkspaceOptions.builder
        .workDir(projectDir).pulumiCommand(pulumi).environmentVariables(pulumiEnvironment).build

      // Deletes the file under ~/.pulumi/workspaces that records the project's selected stack.
      // Unlike `stack rm`, it succeeds when a failed `destroy` left resources in the stack.
      def unselect(): Unit =
        val _ = pulumi.run(List("stack", "unselect").asJava,
            CommandRunOptions.builder.workingDir(projectDir).additionalEnv(pulumiEnvironment).build)
      guarantee(unselect()):
        val stack = LocalWorkspace.createStack(projectName, "test", program.asJava, options)
        stack.setAllConfig(config.view.mapValues(ConfigValue(_)).toMap.asJava)
        def destroy(): Unit =
          val _ = stack.destroy()
        guarantee(destroy()):
          body(stack.up().outputs.asScala.view.mapValues(_.value.toString).toMap)

  private def deleteRecursively(dir: Path): Unit =
    Using.resource(Files.walk(dir).nn): paths =>
      paths.sorted(Comparator.reverseOrder[Path]).forEach(Files.delete(_))
