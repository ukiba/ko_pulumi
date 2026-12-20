package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object serialconsole:
  /**
   * Represents the serial port of the parent resource.
   * 
   * Uses Azure REST API version 2018-05-01. In version 2.x of the Azure Native provider, it used API version 2018-05-01.
   */
  inline def SerialPort(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.serialconsole.SerialPortArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.serialconsole.SerialPortArgs.builder
    com.pulumi.azurenative.serialconsole.SerialPort(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SerialconsoleFunctions:
    /**
     * Gets the configured settings for a serial port
     * 
     * Uses Azure REST API version 2018-05-01.
     */
    inline def getSerialPort(args: Endofunction[com.pulumi.azurenative.serialconsole.inputs.GetSerialPortArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.serialconsole.outputs.GetSerialPortResult] =
      val argsBuilder = com.pulumi.azurenative.serialconsole.inputs.GetSerialPortArgs.builder
      com.pulumi.azurenative.serialconsole.SerialconsoleFunctions.getSerialPort(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the configured settings for a serial port
     * 
     * Uses Azure REST API version 2018-05-01.
     */
    inline def getSerialPortPlain(args: Endofunction[com.pulumi.azurenative.serialconsole.inputs.GetSerialPortPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.serialconsole.outputs.GetSerialPortResult] =
      val argsBuilder = com.pulumi.azurenative.serialconsole.inputs.GetSerialPortPlainArgs.builder
      com.pulumi.azurenative.serialconsole.SerialconsoleFunctions.getSerialPortPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
