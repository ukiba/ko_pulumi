package org.ukiba.ko_pulumi
package azurenative

object offazurespringboot_ext:
  extension (builder: com.pulumi.azurenative.offazurespringboot.SpringbootappArgs.Builder)
    /**
     * @param properties The springbootapps resource definition.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazurespringboot.SpringbootappArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazurespringboot.SpringbootserverArgs.Builder)
    /**
     * @param properties The springbootservers resource definition.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootserversPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazurespringboot.SpringbootserverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootserversPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazurespringboot.SpringbootsiteArgs.Builder)
    /**
     * @param extendedLocation The extended location definition.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootsitesModelExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.offazurespringboot.SpringbootsiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootsitesModelExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The springbootsites resource definition.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootsitesPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazurespringboot.SpringbootsiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootsitesPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder)
    /**
     * @param applicationConfigurations The application configuration file list.
     * @return builder
     */
    inline def applicationConfigurations(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesApplicationConfigurationsArgs.Builder]*):
        com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesApplicationConfigurationsArgs.builder
      builder.applicationConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param errors The list of errors.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.ErrorArgs.Builder]*):
        com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.ErrorArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)

    /**
     * @param instances The breakdown info for app instances on all the servers
     * @return builder
     */
    inline def instances(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesInstancesArgs.Builder]*):
        com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesInstancesArgs.builder
      builder.instances(args.map(_(argsBuilder).build)*)

    /**
     * @param miscs The other types of date collected.
     * @return builder
     */
    inline def miscs(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesMiscsArgs.Builder]*):
        com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.SpringbootappsPropertiesMiscsArgs.builder
      builder.miscs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.offazurespringboot.inputs.SpringbootserversPropertiesArgs.Builder)
    /**
     * @param errors The list of errors.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.ErrorArgs.Builder]*):
        com.pulumi.azurenative.offazurespringboot.inputs.SpringbootserversPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.ErrorArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)
