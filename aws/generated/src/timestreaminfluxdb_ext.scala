package org.ukiba.ko_pulumi
package aws

object timestreaminfluxdb_ext:
  extension (builder: com.pulumi.aws.timestreaminfluxdb.DbBackupArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbBackupArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder)
    /**
     * @param dbBackupConfigurations Automated backup schedules for the DB cluster. Up to four blocks are supported. This argument is updatable. See `dbBackupConfiguration` Block below.
     * @return builder
     */
    inline def dbBackupConfigurations(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterDbBackupConfigurationArgs.Builder]*):
        com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder =
      def argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterDbBackupConfigurationArgs.builder
      builder.dbBackupConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param logDeliveryConfiguration Configuration for sending InfluxDB engine logs to a specified S3 bucket. This argument is updatable.
     * @return builder
     */
    inline def logDeliveryConfiguration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.builder
      builder.logDeliveryConfiguration(args(argsBuilder).build)

    /**
     * @param maintenanceSchedule Maintenance schedule for the DB cluster, including the preferred maintenance window and timezone. This argument is updatable. This field is only supported for InfluxDB V3 clusters (when using an InfluxDB V3 DB parameter group).
     * @return builder
     */
    inline def maintenanceSchedule(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterMaintenanceScheduleArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterMaintenanceScheduleArgs.builder
      builder.maintenanceSchedule(args(argsBuilder).build)

    /**
     * @param restore Restore the DB cluster from an existing backup instead of creating a new one. Adding the block or changing its arguments replaces the DB cluster. Removing the block after creation leaves the DB cluster in place, unless arguments for a normal create such as `bucket` or `password` are set at the same time, which replaces it. See `restore` Block below.
     * @return builder
     */
    inline def restore(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterRestoreArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterRestoreArgs.builder
      builder.restore(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder)
    /**
     * @param dbBackupConfigurations Automated backup schedules for the DB instance. Up to four blocks are supported. This argument is updatable. See `dbBackupConfiguration` Block below.
     * @return builder
     */
    inline def dbBackupConfigurations(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceDbBackupConfigurationArgs.Builder]*):
        com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder =
      def argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceDbBackupConfigurationArgs.builder
      builder.dbBackupConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param logDeliveryConfiguration Configuration for sending InfluxDB engine logs to a specified S3 bucket. This argument is updatable.
     * @return builder
     */
    inline def logDeliveryConfiguration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.builder
      builder.logDeliveryConfiguration(args(argsBuilder).build)

    /**
     * @param maintenanceSchedule Maintenance schedule for the DB instance, including the preferred maintenance window and timezone. This argument is updatable.
     * @return builder
     */
    inline def maintenanceSchedule(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceMaintenanceScheduleArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceMaintenanceScheduleArgs.builder
      builder.maintenanceSchedule(args(argsBuilder).build)

    /**
     * @param restore Restore the DB instance from an existing backup instead of creating a new one. Adding the block or changing its arguments replaces the DB instance. Removing the block after creation leaves the DB instance in place, unless arguments for a normal create such as `bucket` or `password` are set at the same time, which replaces it. See `restore` Block below.
     * @return builder
     */
    inline def restore(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceRestoreArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceRestoreArgs.builder
      builder.restore(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbBackupTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.Builder)
    /**
     * @param s3Configuration Configuration for S3 bucket log delivery.
     * @return builder
     */
    inline def s3Configuration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationS3ConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationS3ConfigurationArgs.builder
      builder.s3Configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder)
    /**
     * @param dbBackupConfigurations Automated backup schedules for the DB cluster. Up to four blocks are supported. This argument is updatable. See `dbBackupConfiguration` Block below.
     * @return builder
     */
    inline def dbBackupConfigurations(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterDbBackupConfigurationArgs.Builder]*):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder =
      def argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterDbBackupConfigurationArgs.builder
      builder.dbBackupConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param logDeliveryConfiguration Configuration for sending InfluxDB engine logs to a specified S3 bucket. This argument is updatable.
     * @return builder
     */
    inline def logDeliveryConfiguration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterLogDeliveryConfigurationArgs.builder
      builder.logDeliveryConfiguration(args(argsBuilder).build)

    /**
     * @param maintenanceSchedule Maintenance schedule for the DB cluster, including the preferred maintenance window and timezone. This argument is updatable. This field is only supported for InfluxDB V3 clusters (when using an InfluxDB V3 DB parameter group).
     * @return builder
     */
    inline def maintenanceSchedule(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterMaintenanceScheduleArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterMaintenanceScheduleArgs.builder
      builder.maintenanceSchedule(args(argsBuilder).build)

    /**
     * @param restore Restore the DB cluster from an existing backup instead of creating a new one. Adding the block or changing its arguments replaces the DB cluster. Removing the block after creation leaves the DB cluster in place, unless arguments for a normal create such as `bucket` or `password` are set at the same time, which replaces it. See `restore` Block below.
     * @return builder
     */
    inline def restore(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterRestoreArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterRestoreArgs.builder
      builder.restore(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbClusterTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.Builder)
    /**
     * @param s3Configuration Configuration for S3 bucket log delivery.
     * @return builder
     */
    inline def s3Configuration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationS3ConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationS3ConfigurationArgs.builder
      builder.s3Configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder)
    /**
     * @param dbBackupConfigurations Automated backup schedules for the DB instance. Up to four blocks are supported. This argument is updatable. See `dbBackupConfiguration` Block below.
     * @return builder
     */
    inline def dbBackupConfigurations(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceDbBackupConfigurationArgs.Builder]*):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder =
      def argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceDbBackupConfigurationArgs.builder
      builder.dbBackupConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param logDeliveryConfiguration Configuration for sending InfluxDB engine logs to a specified S3 bucket. This argument is updatable.
     * @return builder
     */
    inline def logDeliveryConfiguration(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceLogDeliveryConfigurationArgs.builder
      builder.logDeliveryConfiguration(args(argsBuilder).build)

    /**
     * @param maintenanceSchedule Maintenance schedule for the DB instance, including the preferred maintenance window and timezone. This argument is updatable.
     * @return builder
     */
    inline def maintenanceSchedule(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceMaintenanceScheduleArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceMaintenanceScheduleArgs.builder
      builder.maintenanceSchedule(args(argsBuilder).build)

    /**
     * @param restore Restore the DB instance from an existing backup instead of creating a new one. Adding the block or changing its arguments replaces the DB instance. Removing the block after creation leaves the DB instance in place, unless arguments for a normal create such as `bucket` or `password` are set at the same time, which replaces it. See `restore` Block below.
     * @return builder
     */
    inline def restore(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceRestoreArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceRestoreArgs.builder
      builder.restore(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceTimeoutsArgs.Builder]):
        com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceState.Builder =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.DbInstanceTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)
