package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions

object edgemarketplace:
  object EdgemarketplaceFunctions:
    /**
     * get access token.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2024-10-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgemarketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOfferAccessToken(args: Endofunction[com.pulumi.azurenative.edgemarketplace.inputs.GetOfferAccessTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edgemarketplace.outputs.GetOfferAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.edgemarketplace.inputs.GetOfferAccessTokenArgs.builder
      com.pulumi.azurenative.edgemarketplace.EdgemarketplaceFunctions.getOfferAccessToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * get access token.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2024-10-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgemarketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOfferAccessTokenPlain(args: Endofunction[com.pulumi.azurenative.edgemarketplace.inputs.GetOfferAccessTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edgemarketplace.outputs.GetOfferAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.edgemarketplace.inputs.GetOfferAccessTokenPlainArgs.builder
      com.pulumi.azurenative.edgemarketplace.EdgemarketplaceFunctions.getOfferAccessTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
