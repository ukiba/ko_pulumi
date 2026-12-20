package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions

object resourcehealth:
  object ResourcehealthFunctions:
    /**
     * Lists impacted resources in the subscription by an event (Security Advisory).
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-10-01, 2023-07-01-preview, 2023-10-01-preview, 2025-04-01, 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcehealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventId(args: Endofunction[com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourcehealth.outputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdResult] =
      val argsBuilder = com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdArgs.builder
      com.pulumi.azurenative.resourcehealth.ResourcehealthFunctions.listSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventId(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists impacted resources in the subscription by an event (Security Advisory).
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-10-01, 2023-07-01-preview, 2023-10-01-preview, 2025-04-01, 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcehealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdPlain(args: Endofunction[com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourcehealth.outputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdResult] =
      val argsBuilder = com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdPlainArgs.builder
      com.pulumi.azurenative.resourcehealth.ResourcehealthFunctions.listSecurityAdvisoryImpactedResourceBySubscriptionIdAndEventIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists impacted resources in the tenant by an event (Security Advisory).
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-10-01, 2023-07-01-preview, 2023-10-01-preview, 2025-04-01, 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcehealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSecurityAdvisoryImpactedResourceByTenantIdAndEventId(args: Endofunction[com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourcehealth.outputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdResult] =
      val argsBuilder = com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdArgs.builder
      com.pulumi.azurenative.resourcehealth.ResourcehealthFunctions.listSecurityAdvisoryImpactedResourceByTenantIdAndEventId(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists impacted resources in the tenant by an event (Security Advisory).
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-10-01, 2023-07-01-preview, 2023-10-01-preview, 2025-04-01, 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcehealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSecurityAdvisoryImpactedResourceByTenantIdAndEventIdPlain(args: Endofunction[com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourcehealth.outputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdResult] =
      val argsBuilder = com.pulumi.azurenative.resourcehealth.inputs.ListSecurityAdvisoryImpactedResourceByTenantIdAndEventIdPlainArgs.builder
      com.pulumi.azurenative.resourcehealth.ResourcehealthFunctions.listSecurityAdvisoryImpactedResourceByTenantIdAndEventIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
