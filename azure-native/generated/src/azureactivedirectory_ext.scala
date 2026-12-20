package org.ukiba.ko_pulumi
package azurenative

object azureactivedirectory_ext:
  extension (builder: com.pulumi.azurenative.azureactivedirectory.B2CTenantArgs.Builder)
    /**
     * @param sku SKU properties of the Azure AD B2C tenant. Learn more about Azure AD B2C billing at [aka.ms/b2cBilling](https://aka.ms/b2cBilling).
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.B2CResourceSKUArgs.Builder]):
        com.pulumi.azurenative.azureactivedirectory.B2CTenantArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.B2CResourceSKUArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureactivedirectory.CIAMTenantArgs.Builder)
    /**
     * @param createTenantProperties These properties are used to create the Azure AD for customers tenant. These properties are not part of the Azure resource.
     * @return builder
     */
    inline def createTenantProperties(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.CreateCIAMTenantPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureactivedirectory.CIAMTenantArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.CreateCIAMTenantPropertiesArgs.builder
      builder.createTenantProperties(args(argsBuilder).build)

    /**
     * @param sku SKU properties of the Azure AD for customers tenant. Learn more about Azure AD for customers billing at [https://aka.ms/ciambilling](https://aka.ms/ciambilling).
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.CIAMResourceSKUArgs.Builder]):
        com.pulumi.azurenative.azureactivedirectory.CIAMTenantArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.CIAMResourceSKUArgs.builder
      builder.sku(args(argsBuilder).build)
