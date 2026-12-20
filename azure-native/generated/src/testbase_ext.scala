package org.ukiba.ko_pulumi
package azurenative

object testbase_ext:
  extension (builder: com.pulumi.azurenative.testbase.ActionRequestArgs.Builder)
    inline def preReleaseAccessRequestSpec(args: Endofunction[com.pulumi.azurenative.testbase.inputs.PreReleaseAccessRequestSpecArgs.Builder]):
        com.pulumi.azurenative.testbase.ActionRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.PreReleaseAccessRequestSpecArgs.builder
      builder.preReleaseAccessRequestSpec(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.CustomerEventArgs.Builder)
    /**
     * @param receivers The notification event receivers.
     * @return builder
     */
    inline def receivers(args: Endofunction[com.pulumi.azurenative.testbase.inputs.NotificationEventReceiverArgs.Builder]*):
        com.pulumi.azurenative.testbase.CustomerEventArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.NotificationEventReceiverArgs.builder
      builder.receivers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.testbase.DraftPackageArgs.Builder)
    /**
     * @param firstPartyApps The list of first party applications to test along with user application.
     * @return builder
     */
    inline def firstPartyApps(args: Endofunction[com.pulumi.azurenative.testbase.inputs.FirstPartyAppDefinitionArgs.Builder]*):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.FirstPartyAppDefinitionArgs.builder
      builder.firstPartyApps(args.map(_(argsBuilder).build)*)

    /**
     * @param galleryApps The list of gallery apps to test along with user application.
     * @return builder
     */
    inline def galleryApps(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GalleryAppDefinitionArgs.Builder]*):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.GalleryAppDefinitionArgs.builder
      builder.galleryApps(args.map(_(argsBuilder).build)*)

    /**
     * @param highlightedFiles The highlight files in the package.
     * @return builder
     */
    inline def highlightedFiles(args: Endofunction[com.pulumi.azurenative.testbase.inputs.HighlightedFileArgs.Builder]*):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.HighlightedFileArgs.builder
      builder.highlightedFiles(args.map(_(argsBuilder).build)*)

    /**
     * @param inplaceUpgradeOSPair Specifies the baseline os and target os for inplace upgrade.
     * @return builder
     */
    inline def inplaceUpgradeOSPair(args: Endofunction[com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.Builder]):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.builder
      builder.inplaceUpgradeOSPair(args(argsBuilder).build)

    /**
     * @param intuneEnrollmentMetadata The metadata of Intune enrollment.
     * @return builder
     */
    inline def intuneEnrollmentMetadata(args: Endofunction[com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.Builder]):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.builder
      builder.intuneEnrollmentMetadata(args(argsBuilder).build)

    /**
     * @param intuneMetadata Metadata used to generate draft package folder and scripts.
     * @return builder
     */
    inline def intuneMetadata(args: Endofunction[com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataArgs.Builder]):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataArgs.builder
      builder.intuneMetadata(args(argsBuilder).build)

    /**
     * @param tabState Tab state.
     * @return builder
     */
    inline def tabState(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TabStateArgs.Builder]):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.TabStateArgs.builder
      builder.tabState(args(argsBuilder).build)

    /**
     * @param targetOSList Specifies the target OSs of specific OS Update types.
     * @return builder
     */
    inline def targetOSList(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TargetOSInfoArgs.Builder]*):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.TargetOSInfoArgs.builder
      builder.targetOSList(args.map(_(argsBuilder).build)*)

    /**
     * @param tests The detailed test information.
     * @return builder
     */
    inline def tests(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TestArgs.Builder]*):
        com.pulumi.azurenative.testbase.DraftPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.TestArgs.builder
      builder.tests(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.testbase.PackageArgs.Builder)
    /**
     * @param firstPartyApps The list of first party applications to test along with user application.
     * @return builder
     */
    inline def firstPartyApps(args: Endofunction[com.pulumi.azurenative.testbase.inputs.FirstPartyAppDefinitionArgs.Builder]*):
        com.pulumi.azurenative.testbase.PackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.FirstPartyAppDefinitionArgs.builder
      builder.firstPartyApps(args.map(_(argsBuilder).build)*)

    /**
     * @param inplaceUpgradeOSPair Specifies the baseline os and target os for inplace upgrade.
     * @return builder
     */
    inline def inplaceUpgradeOSPair(args: Endofunction[com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.Builder]):
        com.pulumi.azurenative.testbase.PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.builder
      builder.inplaceUpgradeOSPair(args(argsBuilder).build)

    /**
     * @param intuneEnrollmentMetadata The metadata of Intune enrollment.
     * @return builder
     */
    inline def intuneEnrollmentMetadata(args: Endofunction[com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.Builder]):
        com.pulumi.azurenative.testbase.PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.builder
      builder.intuneEnrollmentMetadata(args(argsBuilder).build)

    /**
     * @param targetOSList Specifies the target OSs of specific OS Update types.
     * @return builder
     */
    inline def targetOSList(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TargetOSInfoArgs.Builder]*):
        com.pulumi.azurenative.testbase.PackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.TargetOSInfoArgs.builder
      builder.targetOSList(args.map(_(argsBuilder).build)*)

    /**
     * @param tests The detailed test information.
     * @return builder
     */
    inline def tests(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TestArgs.Builder]*):
        com.pulumi.azurenative.testbase.PackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.TestArgs.builder
      builder.tests(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.testbase.TestBaseAccountArgs.Builder)
    /**
     * @param identity The identity of the testBaseAccount.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.testbase.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.testbase.TestBaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU of the Test Base Account.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.testbase.inputs.TestBaseAccountSKUArgs.Builder]):
        com.pulumi.azurenative.testbase.TestBaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.TestBaseAccountSKUArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataArgs.Builder)
    /**
     * @param intuneApp The Metadata of the Intune App through intunewin file uploading.
     * @return builder
     */
    inline def intuneApp(args: Endofunction[com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataItemArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataItemArgs.builder
      builder.intuneApp(args(argsBuilder).build)

    /**
     * @param intuneAppDependencies The Metadata of dependencies of the Intune App through intunewin file uploading.
     * @return builder
     */
    inline def intuneAppDependencies(args: Endofunction[com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataItemArgs.Builder]*):
        com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.DraftPackageIntuneAppMetadataItemArgs.builder
      builder.intuneAppDependencies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.Builder)
    /**
     * @param baselineOS Specifies the baseline os for in-place upgrade tests.
     * @return builder
     */
    inline def baselineOS(args: Endofunction[com.pulumi.azurenative.testbase.inputs.OsPropertiesArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.InplaceUpgradeOSInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.OsPropertiesArgs.builder
      builder.baselineOS(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.Builder)
    /**
     * @param appList The enrolled Intune apps.
     * @return builder
     */
    inline def appList(args: Endofunction[com.pulumi.azurenative.testbase.inputs.EnrolledIntuneAppArgs.Builder]*):
        com.pulumi.azurenative.testbase.inputs.IntuneEnrollmentMetadataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.EnrolledIntuneAppArgs.builder
      builder.appList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.testbase.inputs.NotificationEventReceiverArgs.Builder)
    /**
     * @param receiverValue The notification event receiver value.
     * @return builder
     */
    inline def receiverValue(args: Endofunction[com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.NotificationEventReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.builder
      builder.receiverValue(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.Builder)
    /**
     * @param distributionGroupListReceiverValue The user object receiver value.
     * @return builder
     */
    inline def distributionGroupListReceiverValue(args: Endofunction[com.pulumi.azurenative.testbase.inputs.DistributionGroupListReceiverValueArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.DistributionGroupListReceiverValueArgs.builder
      builder.distributionGroupListReceiverValue(args(argsBuilder).build)

    /**
     * @param subscriptionReceiverValue The user object receiver value.
     * @return builder
     */
    inline def subscriptionReceiverValue(args: Endofunction[com.pulumi.azurenative.testbase.inputs.SubscriptionReceiverValueArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.SubscriptionReceiverValueArgs.builder
      builder.subscriptionReceiverValue(args(argsBuilder).build)

    /**
     * @param userObjectReceiverValue The user object receiver value.
     * @return builder
     */
    inline def userObjectReceiverValue(args: Endofunction[com.pulumi.azurenative.testbase.inputs.UserObjectReceiverValueArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.NotificationReceiverValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.UserObjectReceiverValueArgs.builder
      builder.userObjectReceiverValue(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.inputs.OsPropertiesArgs.Builder)
    /**
     * @param releaseProperties The properties of the OS release.
     * @return builder
     */
    inline def releaseProperties(args: Endofunction[com.pulumi.azurenative.testbase.inputs.ReleasePropertiesArgs.Builder]):
        com.pulumi.azurenative.testbase.inputs.OsPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.ReleasePropertiesArgs.builder
      builder.releaseProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.testbase.inputs.TestArgs.Builder)
    /**
     * @param commands The commands used in the test.
     * @return builder
     */
    inline def commands(args: Endofunction[com.pulumi.azurenative.testbase.inputs.CommandArgs.Builder]*):
        com.pulumi.azurenative.testbase.inputs.TestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.testbase.inputs.CommandArgs.builder
      builder.commands(args.map(_(argsBuilder).build)*)
