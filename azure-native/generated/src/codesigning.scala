package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object codesigning:
  /**
   * Certificate profile resource.
   * 
   * Uses Azure REST API version 2024-09-30-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-05-preview.
   * 
   * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CertificateProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.codesigning.CertificateProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.codesigning.CertificateProfileArgs.builder
    com.pulumi.azurenative.codesigning.CertificateProfile(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Artifact signing account resource.
   * 
   * Uses Azure REST API version 2024-09-30-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-05-preview.
   * 
   * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CodeSigningAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.codesigning.CodeSigningAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.codesigning.CodeSigningAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.codesigning.CodeSigningAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CodesigningFunctions:
    /**
     * Get details of a certificate profile.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     * 
     * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateProfile(args: Endofunction[com.pulumi.azurenative.codesigning.inputs.GetCertificateProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.codesigning.outputs.GetCertificateProfileResult] =
      val argsBuilder = com.pulumi.azurenative.codesigning.inputs.GetCertificateProfileArgs.builder
      com.pulumi.azurenative.codesigning.CodesigningFunctions.getCertificateProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get details of a certificate profile.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     * 
     * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateProfilePlain(args: Endofunction[com.pulumi.azurenative.codesigning.inputs.GetCertificateProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.codesigning.outputs.GetCertificateProfileResult] =
      val argsBuilder = com.pulumi.azurenative.codesigning.inputs.GetCertificateProfilePlainArgs.builder
      com.pulumi.azurenative.codesigning.CodesigningFunctions.getCertificateProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an artifact Signing Account.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     * 
     * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCodeSigningAccount(args: Endofunction[com.pulumi.azurenative.codesigning.inputs.GetCodeSigningAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.codesigning.outputs.GetCodeSigningAccountResult] =
      val argsBuilder = com.pulumi.azurenative.codesigning.inputs.GetCodeSigningAccountArgs.builder
      com.pulumi.azurenative.codesigning.CodesigningFunctions.getCodeSigningAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an artifact Signing Account.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     * 
     * Other available API versions: 2024-02-05-preview, 2025-10-13, 2026-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native codesigning [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCodeSigningAccountPlain(args: Endofunction[com.pulumi.azurenative.codesigning.inputs.GetCodeSigningAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.codesigning.outputs.GetCodeSigningAccountResult] =
      val argsBuilder = com.pulumi.azurenative.codesigning.inputs.GetCodeSigningAccountPlainArgs.builder
      com.pulumi.azurenative.codesigning.CodesigningFunctions.getCodeSigningAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
