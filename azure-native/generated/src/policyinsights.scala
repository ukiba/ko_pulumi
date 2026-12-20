package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object policyinsights:
  /**
   * An attestation resource.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AttestationAtResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.AttestationAtResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.AttestationAtResourceArgs.builder
    com.pulumi.azurenative.policyinsights.AttestationAtResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An attestation resource.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AttestationAtResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.AttestationAtResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.AttestationAtResourceGroupArgs.builder
    com.pulumi.azurenative.policyinsights.AttestationAtResourceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An attestation resource.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AttestationAtSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.AttestationAtSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.AttestationAtSubscriptionArgs.builder
    com.pulumi.azurenative.policyinsights.AttestationAtSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PolicyinsightsFunctions:
    /**
     * Gets an existing attestation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtResource(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing attestation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtResourcePlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourcePlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing attestation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtResourceGroup(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceGroupArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing attestation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtResourceGroupPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing attestation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtSubscription(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtSubscriptionArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing attestation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttestationAtSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetAttestationAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetAttestationAtSubscriptionPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getAttestationAtSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing remediation at management group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtManagementGroup(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtManagementGroupArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing remediation at management group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing remediation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtResource(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing remediation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtResourcePlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourcePlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing remediation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtResourceGroup(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceGroupArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing remediation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtResourceGroupPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing remediation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtSubscription(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtSubscriptionArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing remediation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRemediationAtSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.GetRemediationAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.GetRemediationAtSubscriptionPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.getRemediationAtSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets all deployments for a remediation at management group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtManagementGroup(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtManagementGroupArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets all deployments for a remediation at management group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets all deployments for a remediation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtResource(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets all deployments for a remediation at resource scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtResourcePlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtResourceResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourcePlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets all deployments for a remediation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtResourceGroup(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceGroupArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets all deployments for a remediation at resource group scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtResourceGroupPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets all deployments for a remediation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtSubscription(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtSubscriptionArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets all deployments for a remediation at subscription scope.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRemediationDeploymentsAtSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.policyinsights.outputs.ListRemediationDeploymentsAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.ListRemediationDeploymentsAtSubscriptionPlainArgs.builder
      com.pulumi.azurenative.policyinsights.PolicyinsightsFunctions.listRemediationDeploymentsAtSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The remediation definition.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2021-10-01.
   * 
   * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RemediationAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.RemediationAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.RemediationAtManagementGroupArgs.builder
    com.pulumi.azurenative.policyinsights.RemediationAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The remediation definition.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2021-10-01.
   * 
   * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RemediationAtResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.RemediationAtResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.RemediationAtResourceArgs.builder
    com.pulumi.azurenative.policyinsights.RemediationAtResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The remediation definition.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2021-10-01.
   * 
   * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RemediationAtResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.RemediationAtResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.RemediationAtResourceGroupArgs.builder
    com.pulumi.azurenative.policyinsights.RemediationAtResourceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The remediation definition.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2021-10-01.
   * 
   * Other available API versions: 2021-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native policyinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RemediationAtSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.policyinsights.RemediationAtSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.policyinsights.RemediationAtSubscriptionArgs.builder
    com.pulumi.azurenative.policyinsights.RemediationAtSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
