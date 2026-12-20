package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azuresphere:
  object AzuresphereFunctions:
    /**
     * Get a Catalog
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getCatalog(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetCatalogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetCatalogArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getCatalog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Catalog
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getCatalogPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetCatalogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetCatalogPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getCatalogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Deployment. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product or device group name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDeployment(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDeploymentArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Deployment. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product or device group name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDeploymentPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDeploymentPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Device. Use &#39;.unassigned&#39; or &#39;.default&#39; for the device group and product names when a device does not belong to a device group and product.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDevice(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDeviceArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Device. Use &#39;.unassigned&#39; or &#39;.default&#39; for the device group and product names when a device does not belong to a device group and product.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDevicePlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDevicePlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DeviceGroup. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product or device group name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDeviceGroup(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDeviceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetDeviceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDeviceGroupArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDeviceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DeviceGroup. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product or device group name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getDeviceGroupPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetDeviceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetDeviceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetDeviceGroupPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getDeviceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Image
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getImage(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetImageResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetImageArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Image
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getImagePlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetImageResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetImagePlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Product. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getProduct(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetProductArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetProductArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getProduct(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Product. &#39;.default&#39; and &#39;.unassigned&#39; are system defined values and cannot be used for product name.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getProductPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.GetProductPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.GetProductPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.getProductPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists deployments for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeployments(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeploymentsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeploymentsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeploymentsArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeployments(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists deployments for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeploymentsPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeploymentsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeploymentsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeploymentsPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeploymentsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the device groups for the catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeviceGroups(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceGroupsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeviceGroupsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceGroupsArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeviceGroups(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the device groups for the catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeviceGroupsPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceGroupsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeviceGroupsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceGroupsPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeviceGroupsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists device insights for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeviceInsights(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceInsightsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeviceInsightsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceInsightsArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeviceInsights(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists device insights for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDeviceInsightsPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceInsightsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDeviceInsightsResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDeviceInsightsPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDeviceInsightsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists devices for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDevices(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDevicesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDevicesResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDevicesArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDevices(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists devices for catalog.
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def listCatalogDevicesPlain(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ListCatalogDevicesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuresphere.outputs.ListCatalogDevicesResult] =
      val argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ListCatalogDevicesPlainArgs.builder
      com.pulumi.azurenative.azuresphere.AzuresphereFunctions.listCatalogDevicesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An Azure Sphere catalog
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def Catalog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.CatalogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuresphere.CatalogArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuresphere.Catalog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An deployment resource belonging to a device group resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def Deployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.DeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuresphere.DeploymentArgs.builder
    com.pulumi.azurenative.azuresphere.Deployment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An device resource belonging to a device group resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def Device(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.DeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuresphere.DeviceArgs.builder
    com.pulumi.azurenative.azuresphere.Device(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An device group resource belonging to a product resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def DeviceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.DeviceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuresphere.DeviceGroupArgs.builder
    com.pulumi.azurenative.azuresphere.DeviceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An image resource belonging to a catalog resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def Image(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.ImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuresphere.ImageArgs.builder
    com.pulumi.azurenative.azuresphere.Image(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An product resource belonging to a catalog resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   */
  inline def Product(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuresphere.ProductArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuresphere.ProductArgs.builder
    com.pulumi.azurenative.azuresphere.Product(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
