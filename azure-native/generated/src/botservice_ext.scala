package org.ukiba.ko_pulumi
package azurenative

object botservice_ext:
  extension (builder: com.pulumi.azurenative.botservice.BotArgs.Builder)
    /**
     * @param properties The set of properties specific to bot resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.BotPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.BotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.BotPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Gets or sets the SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.botservice.BotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.BotConnectionArgs.Builder)
    /**
     * @param properties The set of properties specific to bot channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ConnectionSettingPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.BotConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ConnectionSettingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Gets or sets the SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.botservice.BotConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.ChannelArgs.Builder)
    /**
     * @param sku Gets or sets the SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.botservice.ChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.botservice.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.botservice.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.AlexaChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Alexa channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.AlexaChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.AlexaChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.AlexaChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.ConnectionSettingPropertiesArgs.Builder)
    /**
     * @param parameters Service Provider Parameters associated with the Connection Setting
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ConnectionSettingParameterArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.ConnectionSettingPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.ConnectionSettingParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.botservice.inputs.DirectLineChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Direct Line channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.DirectLineChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.DirectLineChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.DirectLineChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.DirectLineChannelPropertiesArgs.Builder)
    /**
     * @param sites The list of Direct Line sites
     * @return builder
     */
    inline def sites(args: Endofunction[com.pulumi.azurenative.botservice.inputs.DirectLineSiteArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.DirectLineChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.DirectLineSiteArgs.builder
      builder.sites(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.botservice.inputs.DirectLineSpeechChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to DirectLine Speech channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.DirectLineSpeechChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.DirectLineSpeechChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.DirectLineSpeechChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.EmailChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to email channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.EmailChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.EmailChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.EmailChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.FacebookChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to bot facebook channel
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.FacebookChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.FacebookChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.FacebookChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.FacebookChannelPropertiesArgs.Builder)
    /**
     * @param pages The list of Facebook pages
     * @return builder
     */
    inline def pages(args: Endofunction[com.pulumi.azurenative.botservice.inputs.FacebookPageArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.FacebookChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.FacebookPageArgs.builder
      builder.pages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.botservice.inputs.KikChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Kik channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.KikChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.KikChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.KikChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.LineChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to line channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.LineChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.LineChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.LineChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.LineChannelPropertiesArgs.Builder)
    /**
     * @param lineRegistrations The list of line channel registrations
     * @return builder
     */
    inline def lineRegistrations(args: Endofunction[com.pulumi.azurenative.botservice.inputs.LineRegistrationArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.LineChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.LineRegistrationArgs.builder
      builder.lineRegistrations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.botservice.inputs.MsTeamsChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Microsoft Teams channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.MsTeamsChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.MsTeamsChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.MsTeamsChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.SkypeChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Skype channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SkypeChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.SkypeChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SkypeChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.SlackChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Slack channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SlackChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.SlackChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SlackChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.SmsChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Sms channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.SmsChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.SmsChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.SmsChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.TelegramChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Telegram channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.TelegramChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.TelegramChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.TelegramChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.TelephonyChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Telephony channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.TelephonyChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.TelephonyChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.TelephonyChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.TelephonyChannelPropertiesArgs.Builder)
    /**
     * @param apiConfigurations The list of Telephony api configuration
     * @return builder
     */
    inline def apiConfigurations(args: Endofunction[com.pulumi.azurenative.botservice.inputs.TelephonyChannelResourceApiConfigurationArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.TelephonyChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.TelephonyChannelResourceApiConfigurationArgs.builder
      builder.apiConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param phoneNumbers The list of Telephony phone numbers
     * @return builder
     */
    inline def phoneNumbers(args: Endofunction[com.pulumi.azurenative.botservice.inputs.TelephonyPhoneNumbersArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.TelephonyChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.TelephonyPhoneNumbersArgs.builder
      builder.phoneNumbers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.botservice.inputs.WebChatChannelArgs.Builder)
    /**
     * @param properties The set of properties specific to Web Chat channel resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.botservice.inputs.WebChatChannelPropertiesArgs.Builder]):
        com.pulumi.azurenative.botservice.inputs.WebChatChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.WebChatChannelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.botservice.inputs.WebChatChannelPropertiesArgs.Builder)
    /**
     * @param sites The list of Web Chat sites
     * @return builder
     */
    inline def sites(args: Endofunction[com.pulumi.azurenative.botservice.inputs.WebChatSiteArgs.Builder]*):
        com.pulumi.azurenative.botservice.inputs.WebChatChannelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.botservice.inputs.WebChatSiteArgs.builder
      builder.sites(args.map(_(argsBuilder).build)*)
