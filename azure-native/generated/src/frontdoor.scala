package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object frontdoor:
  /**
   * Defines the properties of an Experiment
   * 
   * Uses Azure REST API version 2025-11-01.
   * 
   * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Experiment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.frontdoor.ExperimentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.frontdoor.ExperimentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.frontdoor.Experiment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Front Door represents a collection of backend endpoints to route traffic to along with rules that specify how traffic is sent there.
   * 
   * Uses Azure REST API version 2025-11-01.
   * 
   * Other available API versions: 2018-08-01, 2019-04-01, 2019-05-01, 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FrontDoor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.frontdoor.FrontDoorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.frontdoor.FrontDoor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object FrontdoorFunctions:
    /**
     * Gets an Experiment by ExperimentName
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperiment(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetExperimentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.frontdoor.outputs.GetExperimentResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetExperimentArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getExperiment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Experiment by ExperimentName
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperimentPlain(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetExperimentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.frontdoor.outputs.GetExperimentResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetExperimentPlainArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getExperimentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Front Door with the specified Front Door name under the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2018-08-01, 2019-04-01, 2019-05-01, 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFrontDoor(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetFrontDoorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.frontdoor.outputs.GetFrontDoorResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetFrontDoorArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getFrontDoor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Front Door with the specified Front Door name under the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2018-08-01, 2019-04-01, 2019-05-01, 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFrontDoorPlain(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetFrontDoorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.frontdoor.outputs.GetFrontDoorResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetFrontDoorPlainArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getFrontDoorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an NetworkExperiment Profile by ProfileName
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkExperimentProfile(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetNetworkExperimentProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.frontdoor.outputs.GetNetworkExperimentProfileResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetNetworkExperimentProfileArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getNetworkExperimentProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an NetworkExperiment Profile by ProfileName
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkExperimentProfilePlain(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetNetworkExperimentProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.frontdoor.outputs.GetNetworkExperimentProfileResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetNetworkExperimentProfilePlainArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getNetworkExperimentProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve protection policy with specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2018-08-01, 2019-03-01, 2019-10-01, 2020-04-01, 2020-11-01, 2021-06-01, 2022-05-01, 2024-02-01, 2025-03-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.frontdoor.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve protection policy with specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2018-08-01, 2019-03-01, 2019-10-01, 2020-04-01, 2020-11-01, 2021-06-01, 2022-05-01, 2024-02-01, 2025-03-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.frontdoor.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Rules Engine Configuration with the specified name within the specified Front Door.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRulesEngine(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetRulesEngineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.frontdoor.outputs.GetRulesEngineResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetRulesEngineArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getRulesEngine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Rules Engine Configuration with the specified name within the specified Front Door.
     * 
     * Uses Azure REST API version 2025-11-01.
     * 
     * Other available API versions: 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRulesEnginePlain(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GetRulesEnginePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.frontdoor.outputs.GetRulesEngineResult] =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GetRulesEnginePlainArgs.builder
      com.pulumi.azurenative.frontdoor.FrontdoorFunctions.getRulesEnginePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Defines an Network Experiment Profile and lists of Experiments
   * 
   * Uses Azure REST API version 2025-11-01.
   * 
   * Other available API versions: 2019-11-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkExperimentProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.frontdoor.NetworkExperimentProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.frontdoor.NetworkExperimentProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.frontdoor.NetworkExperimentProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines web application firewall policy.
   * 
   * Uses Azure REST API version 2025-11-01.
   * 
   * Other available API versions: 2018-08-01, 2019-03-01, 2019-10-01, 2020-04-01, 2020-11-01, 2021-06-01, 2022-05-01, 2024-02-01, 2025-03-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.frontdoor.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.frontdoor.PolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.frontdoor.Policy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A rules engine configuration containing a list of rules that will run to modify the runtime behavior of the request and response.
   * 
   * Uses Azure REST API version 2025-11-01.
   * 
   * Other available API versions: 2020-01-01, 2020-04-01, 2020-05-01, 2021-06-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native frontdoor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RulesEngine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.frontdoor.RulesEngineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.frontdoor.RulesEngineArgs.builder
    com.pulumi.azurenative.frontdoor.RulesEngine(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
