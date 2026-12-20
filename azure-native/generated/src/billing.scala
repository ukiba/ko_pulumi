package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object billing:
  /**
   * An associated tenant.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2024-04-01.
   */
  inline def AssociatedTenant(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.AssociatedTenantArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.AssociatedTenantArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.AssociatedTenant(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BillingFunctions:
    /**
     * Gets an associated tenant by ID.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getAssociatedTenant(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetAssociatedTenantArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetAssociatedTenantResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetAssociatedTenantArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getAssociatedTenant(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an associated tenant by ID.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getAssociatedTenantPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetAssociatedTenantPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetAssociatedTenantResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetAssociatedTenantPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getAssociatedTenantPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a billing profile by its ID. The operation is supported for billing accounts with agreement type Microsoft Customer Agreement and Microsoft Partner Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getBillingProfile(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetBillingProfileResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingProfileArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a billing profile by its ID. The operation is supported for billing accounts with agreement type Microsoft Customer Agreement and Microsoft Partner Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getBillingProfilePlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetBillingProfileResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingProfilePlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a role assignment for the caller on a billing account. The operation is supported for billing accounts with agreement type Microsoft Partner Agreement, Microsoft Customer Agreement or Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByBillingAccount(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByBillingAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByBillingAccountResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByBillingAccountArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByBillingAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a role assignment for the caller on a billing account. The operation is supported for billing accounts with agreement type Microsoft Partner Agreement, Microsoft Customer Agreement or Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByBillingAccountPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByBillingAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByBillingAccountResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByBillingAccountPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByBillingAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a role assignment for the caller on a department. The operation is supported only for billing accounts with agreement type Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByDepartment(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByDepartmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByDepartmentResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByDepartmentArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByDepartment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a role assignment for the caller on a department. The operation is supported only for billing accounts with agreement type Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByDepartmentPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByDepartmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByDepartmentResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByDepartmentPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByDepartmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a role assignment for the caller on a enrollment Account. The operation is supported only for billing accounts with agreement type Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByEnrollmentAccount(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByEnrollmentAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByEnrollmentAccountResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByEnrollmentAccountArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByEnrollmentAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a role assignment for the caller on a enrollment Account. The operation is supported only for billing accounts with agreement type Enterprise Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingRoleAssignmentByEnrollmentAccountPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByEnrollmentAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetBillingRoleAssignmentByEnrollmentAccountResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetBillingRoleAssignmentByEnrollmentAccountPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getBillingRoleAssignmentByEnrollmentAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an invoice section by its ID. The operation is supported only for billing accounts with agreement type Microsoft Customer Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getInvoiceSection(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetInvoiceSectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.GetInvoiceSectionResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetInvoiceSectionArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getInvoiceSection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an invoice section by its ID. The operation is supported only for billing accounts with agreement type Microsoft Customer Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getInvoiceSectionPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.GetInvoiceSectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.GetInvoiceSectionResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.GetInvoiceSectionPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.getInvoiceSectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the invoice sections for which the user has permission to create Azure subscriptions. The operation is supported only for billing accounts with agreement type Microsoft Customer Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2020-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBillingAccountInvoiceSectionsByCreateSubscriptionPermission(args: Endofunction[com.pulumi.azurenative.billing.inputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billing.outputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.listBillingAccountInvoiceSectionsByCreateSubscriptionPermission(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the invoice sections for which the user has permission to create Azure subscriptions. The operation is supported only for billing accounts with agreement type Microsoft Customer Agreement.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2020-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBillingAccountInvoiceSectionsByCreateSubscriptionPermissionPlain(args: Endofunction[com.pulumi.azurenative.billing.inputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billing.outputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionResult] =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.ListBillingAccountInvoiceSectionsByCreateSubscriptionPermissionPlainArgs.builder
      com.pulumi.azurenative.billing.BillingFunctions.listBillingAccountInvoiceSectionsByCreateSubscriptionPermissionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A billing profile.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2024-04-01.
   */
  inline def BillingProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.BillingProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.BillingProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.BillingProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of the billing role assignment.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01-preview.
   * 
   * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BillingRoleAssignmentByBillingAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.BillingRoleAssignmentByBillingAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.BillingRoleAssignmentByBillingAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.BillingRoleAssignmentByBillingAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of the billing role assignment.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01-preview.
   * 
   * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BillingRoleAssignmentByDepartment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.BillingRoleAssignmentByDepartmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.BillingRoleAssignmentByDepartmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.BillingRoleAssignmentByDepartment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of the billing role assignment.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01-preview.
   * 
   * Other available API versions: 2019-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billing [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BillingRoleAssignmentByEnrollmentAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.BillingRoleAssignmentByEnrollmentAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.BillingRoleAssignmentByEnrollmentAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.BillingRoleAssignmentByEnrollmentAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An invoice section.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2024-04-01.
   */
  inline def InvoiceSection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billing.InvoiceSectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billing.InvoiceSectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billing.InvoiceSection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
