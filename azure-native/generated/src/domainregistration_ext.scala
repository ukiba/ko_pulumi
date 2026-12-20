package org.ukiba.ko_pulumi
package azurenative

object domainregistration_ext:
  extension (builder: com.pulumi.azurenative.domainregistration.DomainArgs.Builder)
    /**
     * @param consent Legal agreement consent.
     * @return builder
     */
    inline def consent(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.DomainPurchaseConsentArgs.Builder]):
        com.pulumi.azurenative.domainregistration.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.DomainPurchaseConsentArgs.builder
      builder.consent(args(argsBuilder).build)

    /**
     * @param contactAdmin Administrative contact.
     * @return builder
     */
    inline def contactAdmin(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder]):
        com.pulumi.azurenative.domainregistration.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ContactArgs.builder
      builder.contactAdmin(args(argsBuilder).build)

    /**
     * @param contactBilling Billing contact.
     * @return builder
     */
    inline def contactBilling(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder]):
        com.pulumi.azurenative.domainregistration.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ContactArgs.builder
      builder.contactBilling(args(argsBuilder).build)

    /**
     * @param contactRegistrant Registrant contact.
     * @return builder
     */
    inline def contactRegistrant(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder]):
        com.pulumi.azurenative.domainregistration.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ContactArgs.builder
      builder.contactRegistrant(args(argsBuilder).build)

    /**
     * @param contactTech Technical contact.
     * @return builder
     */
    inline def contactTech(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder]):
        com.pulumi.azurenative.domainregistration.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ContactArgs.builder
      builder.contactTech(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder)
    /**
     * @param addressMailing Mailing address.
     * @return builder
     */
    inline def addressMailing(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.AddressArgs.Builder]):
        com.pulumi.azurenative.domainregistration.inputs.ContactArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.AddressArgs.builder
      builder.addressMailing(args(argsBuilder).build)
