package org.ukiba.ko_pulumi
package azurenative

object notificationhubs_ext:
  extension (builder: com.pulumi.azurenative.notificationhubs.NamespaceArgs.Builder)
    /**
     * @param networkAcls A collection of network authorization rules.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.NetworkAclsArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.NetworkAclsArgs.builder
      builder.networkAcls(args(argsBuilder).build)

    /**
     * @param pnsCredentials Collection of Notification Hub or Notification Hub Namespace PNS credentials.
     * @return builder
     */
    inline def pnsCredentials(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.builder
      builder.pnsCredentials(args(argsBuilder).build)

    /**
     * @param sku The Sku description for a namespace
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder)
    /**
     * @param admCredential Description of a NotificationHub AdmCredential.
     * @return builder
     */
    inline def admCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.AdmCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.AdmCredentialArgs.builder
      builder.admCredential(args(argsBuilder).build)

    /**
     * @param apnsCredential Description of a NotificationHub ApnsCredential.
     * @return builder
     */
    inline def apnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ApnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ApnsCredentialArgs.builder
      builder.apnsCredential(args(argsBuilder).build)

    /**
     * @param baiduCredential Description of a NotificationHub BaiduCredential.
     * @return builder
     */
    inline def baiduCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.BaiduCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.BaiduCredentialArgs.builder
      builder.baiduCredential(args(argsBuilder).build)

    /**
     * @param browserCredential Description of a NotificationHub BrowserCredential.
     * @return builder
     */
    inline def browserCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.BrowserCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.BrowserCredentialArgs.builder
      builder.browserCredential(args(argsBuilder).build)

    /**
     * @param fcmV1Credential Description of a NotificationHub FcmV1Credential.
     * @return builder
     */
    inline def fcmV1Credential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.FcmV1CredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.FcmV1CredentialArgs.builder
      builder.fcmV1Credential(args(argsBuilder).build)

    /**
     * @param gcmCredential Description of a NotificationHub GcmCredential.
     * @return builder
     */
    inline def gcmCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GcmCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GcmCredentialArgs.builder
      builder.gcmCredential(args(argsBuilder).build)

    /**
     * @param mpnsCredential Description of a NotificationHub MpnsCredential.
     * @return builder
     */
    inline def mpnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.MpnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.MpnsCredentialArgs.builder
      builder.mpnsCredential(args(argsBuilder).build)

    /**
     * @param sku The Sku description for a namespace
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param wnsCredential Description of a NotificationHub WnsCredential.
     * @return builder
     */
    inline def wnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.WnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.WnsCredentialArgs.builder
      builder.wnsCredential(args(argsBuilder).build)

    /**
     * @param xiaomiCredential Description of a NotificationHub XiaomiCredential.
     * @return builder
     */
    inline def xiaomiCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.XiaomiCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.XiaomiCredentialArgs.builder
      builder.xiaomiCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.notificationhubs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Private Endpoint Connection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.notificationhubs.inputs.NetworkAclsArgs.Builder)
    /**
     * @param ipRules List of IP rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.IpRuleArgs.Builder]*):
        com.pulumi.azurenative.notificationhubs.inputs.NetworkAclsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.IpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param publicNetworkRule A default (public Internet) network authorization rule, which contains rights if no other network rule matches.
     * @return builder
     */
    inline def publicNetworkRule(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.PublicInternetAuthorizationRuleArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.NetworkAclsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.PublicInternetAuthorizationRuleArgs.builder
      builder.publicNetworkRule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder)
    /**
     * @param admCredential Description of a NotificationHub AdmCredential.
     * @return builder
     */
    inline def admCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.AdmCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.AdmCredentialArgs.builder
      builder.admCredential(args(argsBuilder).build)

    /**
     * @param apnsCredential Description of a NotificationHub ApnsCredential.
     * @return builder
     */
    inline def apnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ApnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ApnsCredentialArgs.builder
      builder.apnsCredential(args(argsBuilder).build)

    /**
     * @param baiduCredential Description of a NotificationHub BaiduCredential.
     * @return builder
     */
    inline def baiduCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.BaiduCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.BaiduCredentialArgs.builder
      builder.baiduCredential(args(argsBuilder).build)

    /**
     * @param browserCredential Description of a NotificationHub BrowserCredential.
     * @return builder
     */
    inline def browserCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.BrowserCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.BrowserCredentialArgs.builder
      builder.browserCredential(args(argsBuilder).build)

    /**
     * @param fcmV1Credential Description of a NotificationHub FcmV1Credential.
     * @return builder
     */
    inline def fcmV1Credential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.FcmV1CredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.FcmV1CredentialArgs.builder
      builder.fcmV1Credential(args(argsBuilder).build)

    /**
     * @param gcmCredential Description of a NotificationHub GcmCredential.
     * @return builder
     */
    inline def gcmCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GcmCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GcmCredentialArgs.builder
      builder.gcmCredential(args(argsBuilder).build)

    /**
     * @param mpnsCredential Description of a NotificationHub MpnsCredential.
     * @return builder
     */
    inline def mpnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.MpnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.MpnsCredentialArgs.builder
      builder.mpnsCredential(args(argsBuilder).build)

    /**
     * @param wnsCredential Description of a NotificationHub WnsCredential.
     * @return builder
     */
    inline def wnsCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.WnsCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.WnsCredentialArgs.builder
      builder.wnsCredential(args(argsBuilder).build)

    /**
     * @param xiaomiCredential Description of a NotificationHub XiaomiCredential.
     * @return builder
     */
    inline def xiaomiCredential(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.XiaomiCredentialArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PnsCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.XiaomiCredentialArgs.builder
      builder.xiaomiCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.notificationhubs.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState State of the Private Link Service connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.RemotePrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.notificationhubs.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.RemotePrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
