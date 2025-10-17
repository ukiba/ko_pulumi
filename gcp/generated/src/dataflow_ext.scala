package org.ukiba.ko_pulumi
package gcp

object dataflow_ext:
  extension (builder: com.pulumi.gcp.dataflow.ConfigStoreSettingArgs.Builder)
    /**
     * @param value The configuration value of the setting.
     * Structure is documented below.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingValueArgs.Builder]):
        com.pulumi.gcp.dataflow.ConfigStoreSettingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingValueArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.PipelineArgs.Builder)
    /**
     * @param scheduleInfo Internal scheduling information for a pipeline. If this information is provided, periodic jobs will be created per the schedule. If not, users are responsible for creating jobs externally.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#schedulespec
     * Structure is documented below.
     * @return builder
     */
    inline def scheduleInfo(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineScheduleInfoArgs.Builder]):
        com.pulumi.gcp.dataflow.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineScheduleInfoArgs.builder
      builder.scheduleInfo(args(argsBuilder).build)

    /**
     * @param workload Workload information for creating new jobs.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#workload
     * Structure is documented below.
     * @return builder
     */
    inline def workload(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.Builder]):
        com.pulumi.gcp.dataflow.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.builder
      builder.workload(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingState.Builder)
    /**
     * @param value The configuration value of the setting.
     * Structure is documented below.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingValueArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingState.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.ConfigStoreSettingValueArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineState.Builder)
    /**
     * @param scheduleInfo Internal scheduling information for a pipeline. If this information is provided, periodic jobs will be created per the schedule. If not, users are responsible for creating jobs externally.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#schedulespec
     * Structure is documented below.
     * @return builder
     */
    inline def scheduleInfo(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineScheduleInfoArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineState.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineScheduleInfoArgs.builder
      builder.scheduleInfo(args(argsBuilder).build)

    /**
     * @param workload Workload information for creating new jobs.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#workload
     * Structure is documented below.
     * @return builder
     */
    inline def workload(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineState.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.builder
      builder.workload(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.Builder)
    /**
     * @param dataflowFlexTemplateRequest Template information and additional parameters needed to launch a Dataflow job using the flex launch API.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#launchflextemplaterequest
     * Structure is documented below.
     * @return builder
     */
    inline def dataflowFlexTemplateRequest(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestArgs.builder
      builder.dataflowFlexTemplateRequest(args(argsBuilder).build)

    /**
     * @param dataflowLaunchTemplateRequest Template information and additional parameters needed to launch a Dataflow job using the standard launch API.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#launchtemplaterequest
     * Structure is documented below.
     * @return builder
     */
    inline def dataflowLaunchTemplateRequest(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestArgs.builder
      builder.dataflowLaunchTemplateRequest(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestArgs.Builder)
    /**
     * @param launchParameter Parameter to launch a job from a Flex Template.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#launchflextemplateparameter
     * Structure is documented below.
     * @return builder
     */
    inline def launchParameter(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterArgs.builder
      builder.launchParameter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterArgs.Builder)
    /**
     * @param environment The runtime environment for the Flex Template job.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#FlexTemplateRuntimeEnvironment
     * Structure is documented below.
     * @return builder
     */
    inline def environment(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterEnvironmentArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowFlexTemplateRequestLaunchParameterEnvironmentArgs.builder
      builder.environment(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestArgs.Builder)
    /**
     * @param launchParameters The parameters of the template to launch. This should be part of the body of the POST request.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#launchtemplateparameters
     * Structure is documented below.
     * @return builder
     */
    inline def launchParameters(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersArgs.builder
      builder.launchParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersArgs.Builder)
    /**
     * @param environment The runtime environment for the job.
     * https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines#RuntimeEnvironment
     * Structure is documented below.
     * @return builder
     */
    inline def environment(args: Endofunction[com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersEnvironmentArgs.Builder]):
        com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersArgs.Builder =
      val argsBuilder = com.pulumi.gcp.dataflow.inputs.PipelineWorkloadDataflowLaunchTemplateRequestLaunchParametersEnvironmentArgs.builder
      builder.environment(args(argsBuilder).build)
