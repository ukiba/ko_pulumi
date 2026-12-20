package org.ukiba.ko_pulumi
package azurenative

object mysqldiscovery_ext:
  extension (builder: com.pulumi.azurenative.mysqldiscovery.MySQLServerArgs.Builder)
    /**
     * @param errors The list of errors.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.ErrorArgs.Builder]*):
        com.pulumi.azurenative.mysqldiscovery.MySQLServerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.ErrorArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mysqldiscovery.MySQLSiteArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.mysqldiscovery.MySQLSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)
