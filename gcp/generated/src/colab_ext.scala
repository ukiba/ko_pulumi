package org.ukiba.ko_pulumi
package gcp

object colab_ext:
  extension (builder: com.pulumi.gcp.colab.NotebookExecutionArgs.Builder)
    /**
     * @param customEnvironmentSpec Compute configuration to use for an execution job
     * Structure is documented below.
     * @return builder
     */
    inline def customEnvironmentSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder]):
        com.pulumi.gcp.colab.NotebookExecutionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.builder
      builder.customEnvironmentSpec(args(argsBuilder).build)

    /**
     * @param dataformRepositorySource The Dataform Repository containing the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def dataformRepositorySource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionDataformRepositorySourceArgs.Builder]):
        com.pulumi.gcp.colab.NotebookExecutionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionDataformRepositorySourceArgs.builder
      builder.dataformRepositorySource(args(argsBuilder).build)

    /**
     * @param directNotebookSource The content of the input notebook in ipynb format.
     * Structure is documented below.
     * @return builder
     */
    inline def directNotebookSource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionDirectNotebookSourceArgs.Builder]):
        com.pulumi.gcp.colab.NotebookExecutionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionDirectNotebookSourceArgs.builder
      builder.directNotebookSource(args(argsBuilder).build)

    /**
     * @param gcsNotebookSource The Cloud Storage uri for the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def gcsNotebookSource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionGcsNotebookSourceArgs.Builder]):
        com.pulumi.gcp.colab.NotebookExecutionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionGcsNotebookSourceArgs.builder
      builder.gcsNotebookSource(args(argsBuilder).build)

    /**
     * @param workbenchRuntime Configuration for a Workbench Instances-based environment.
     * Structure is documented below.
     * @return builder
     */
    inline def workbenchRuntime(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.Builder]):
        com.pulumi.gcp.colab.NotebookExecutionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.builder
      builder.workbenchRuntime(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.RuntimeArgs.Builder)
    /**
     * @param notebookRuntimeTemplateRef &#39;Runtime specific information used for NotebookRuntime creation.&#39;
     * Structure is documented below.
     * @return builder
     */
    inline def notebookRuntimeTemplateRef(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeNotebookRuntimeTemplateRefArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeNotebookRuntimeTemplateRefArgs.builder
      builder.notebookRuntimeTemplateRef(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder)
    /**
     * @param dataPersistentDiskSpec The configuration for the data disk of the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def dataPersistentDiskSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateDataPersistentDiskSpecArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateDataPersistentDiskSpecArgs.builder
      builder.dataPersistentDiskSpec(args(argsBuilder).build)

    /**
     * @param encryptionSpec Customer-managed encryption key spec for the notebook runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def encryptionSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateEncryptionSpecArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateEncryptionSpecArgs.builder
      builder.encryptionSpec(args(argsBuilder).build)

    /**
     * @param eucConfig EUC configuration of the NotebookRuntimeTemplate.
     * Structure is documented below.
     * @return builder
     */
    inline def eucConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateEucConfigArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateEucConfigArgs.builder
      builder.eucConfig(args(argsBuilder).build)

    /**
     * @param idleShutdownConfig Notebook Idle Shutdown configuration for the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def idleShutdownConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIdleShutdownConfigArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIdleShutdownConfigArgs.builder
      builder.idleShutdownConfig(args(argsBuilder).build)

    /**
     * @param machineSpec &#39;The machine configuration of the runtime.&#39;
     * Structure is documented below.
     * @return builder
     */
    inline def machineSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateMachineSpecArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateMachineSpecArgs.builder
      builder.machineSpec(args(argsBuilder).build)

    /**
     * @param networkSpec The network configuration for the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def networkSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateNetworkSpecArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateNetworkSpecArgs.builder
      builder.networkSpec(args(argsBuilder).build)

    /**
     * @param shieldedVmConfig Runtime Shielded VM spec.
     * Structure is documented below.
     * @return builder
     */
    inline def shieldedVmConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateShieldedVmConfigArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateShieldedVmConfigArgs.builder
      builder.shieldedVmConfig(args(argsBuilder).build)

    /**
     * @param softwareConfig The notebook software configuration of the notebook runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def softwareConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.builder
      builder.softwareConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.RuntimeTemplateIamBindingArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateIamBindingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.RuntimeTemplateIamMemberArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.colab.RuntimeTemplateIamMemberArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.ScheduleArgs.Builder)
    /**
     * @param createNotebookExecutionJobRequest Request for google_colab_notebook_execution.
     * Structure is documented below.
     * @return builder
     */
    inline def createNotebookExecutionJobRequest(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.Builder]):
        com.pulumi.gcp.colab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.builder
      builder.createNotebookExecutionJobRequest(args(argsBuilder).build)

    /**
     * @param createPipelineJobRequest Request message for PipelineService.CreatePipelineJob.
     * Structure is documented below.
     * @return builder
     */
    inline def createPipelineJobRequest(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.Builder]):
        com.pulumi.gcp.colab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.builder
      builder.createPipelineJobRequest(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder)
    /**
     * @param machineSpec &#39;The machine configuration of the runtime.&#39;
     * Structure is documented below.
     * @return builder
     */
    inline def machineSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecMachineSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecMachineSpecArgs.builder
      builder.machineSpec(args(argsBuilder).build)

    /**
     * @param networkSpec The network configuration for the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def networkSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecNetworkSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecNetworkSpecArgs.builder
      builder.networkSpec(args(argsBuilder).build)

    /**
     * @param persistentDiskSpec The configuration for the data disk of the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def persistentDiskSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecPersistentDiskSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecPersistentDiskSpecArgs.builder
      builder.persistentDiskSpec(args(argsBuilder).build)

    /**
     * @param shieldedInstanceConfig Shielded VM configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def shieldedInstanceConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecShieldedInstanceConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecShieldedInstanceConfigArgs.builder
      builder.shieldedInstanceConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder)
    /**
     * @param customEnvironmentSpec Compute configuration to use for an execution job
     * Structure is documented below.
     * @return builder
     */
    inline def customEnvironmentSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionCustomEnvironmentSpecArgs.builder
      builder.customEnvironmentSpec(args(argsBuilder).build)

    /**
     * @param dataformRepositorySource The Dataform Repository containing the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def dataformRepositorySource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionDataformRepositorySourceArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionDataformRepositorySourceArgs.builder
      builder.dataformRepositorySource(args(argsBuilder).build)

    /**
     * @param directNotebookSource The content of the input notebook in ipynb format.
     * Structure is documented below.
     * @return builder
     */
    inline def directNotebookSource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionDirectNotebookSourceArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionDirectNotebookSourceArgs.builder
      builder.directNotebookSource(args(argsBuilder).build)

    /**
     * @param gcsNotebookSource The Cloud Storage uri for the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def gcsNotebookSource(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionGcsNotebookSourceArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionGcsNotebookSourceArgs.builder
      builder.gcsNotebookSource(args(argsBuilder).build)

    /**
     * @param workbenchRuntime Configuration for a Workbench Instances-based environment.
     * Structure is documented below.
     * @return builder
     */
    inline def workbenchRuntime(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.builder
      builder.workbenchRuntime(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.Builder)
    /**
     * @param customContainerImage Use a container image to start the workbench instance.
     * Structure is documented below.
     * @return builder
     */
    inline def customContainerImage(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeCustomContainerImageArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeCustomContainerImageArgs.builder
      builder.customContainerImage(args(argsBuilder).build)

    /**
     * @param vmImage Custom Compute Engine VM image for the Workbench instance.
     * Structure is documented below.
     * @return builder
     */
    inline def vmImage(args: Endofunction[com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeVmImageArgs.Builder]):
        com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.NotebookExecutionWorkbenchRuntimeVmImageArgs.builder
      builder.vmImage(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.RuntimeState.Builder)
    /**
     * @param notebookRuntimeTemplateRef &#39;Runtime specific information used for NotebookRuntime creation.&#39;
     * Structure is documented below.
     * @return builder
     */
    inline def notebookRuntimeTemplateRef(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeNotebookRuntimeTemplateRefArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeNotebookRuntimeTemplateRefArgs.builder
      builder.notebookRuntimeTemplateRef(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder)
    /**
     * @param colabImage Colab Image Configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def colabImage(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigColabImageArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigColabImageArgs.builder
      builder.colabImage(args(argsBuilder).build)

    /**
     * @param envs Environment variables to be passed to the container.
     * Structure is documented below.
     * @return builder
     */
    inline def envs(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigEnvArgs.Builder]*):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigEnvArgs.builder
      builder.envs(args.map(_(argsBuilder).build)*)

    /**
     * @param postStartupScriptConfig Post startup script config.
     * Structure is documented below.
     * @return builder
     */
    inline def postStartupScriptConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigPostStartupScriptConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigPostStartupScriptConfigArgs.builder
      builder.postStartupScriptConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder)
    /**
     * @param dataPersistentDiskSpec The configuration for the data disk of the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def dataPersistentDiskSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateDataPersistentDiskSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateDataPersistentDiskSpecArgs.builder
      builder.dataPersistentDiskSpec(args(argsBuilder).build)

    /**
     * @param encryptionSpec Customer-managed encryption key spec for the notebook runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def encryptionSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateEncryptionSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateEncryptionSpecArgs.builder
      builder.encryptionSpec(args(argsBuilder).build)

    /**
     * @param eucConfig EUC configuration of the NotebookRuntimeTemplate.
     * Structure is documented below.
     * @return builder
     */
    inline def eucConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateEucConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateEucConfigArgs.builder
      builder.eucConfig(args(argsBuilder).build)

    /**
     * @param idleShutdownConfig Notebook Idle Shutdown configuration for the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def idleShutdownConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateIdleShutdownConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateIdleShutdownConfigArgs.builder
      builder.idleShutdownConfig(args(argsBuilder).build)

    /**
     * @param machineSpec &#39;The machine configuration of the runtime.&#39;
     * Structure is documented below.
     * @return builder
     */
    inline def machineSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateMachineSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateMachineSpecArgs.builder
      builder.machineSpec(args(argsBuilder).build)

    /**
     * @param networkSpec The network configuration for the runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def networkSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateNetworkSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateNetworkSpecArgs.builder
      builder.networkSpec(args(argsBuilder).build)

    /**
     * @param shieldedVmConfig Runtime Shielded VM spec.
     * Structure is documented below.
     * @return builder
     */
    inline def shieldedVmConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateShieldedVmConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateShieldedVmConfigArgs.builder
      builder.shieldedVmConfig(args(argsBuilder).build)

    /**
     * @param softwareConfig The notebook software configuration of the notebook runtime.
     * Structure is documented below.
     * @return builder
     */
    inline def softwareConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.RuntimeTemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.RuntimeTemplateSoftwareConfigArgs.builder
      builder.softwareConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.Builder)
    /**
     * @param notebookExecutionJob The NotebookExecutionJob to create.
     * Structure is documented below.
     * @return builder
     */
    inline def notebookExecutionJob(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.builder
      builder.notebookExecutionJob(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder)
    /**
     * @param customEnvironmentSpec Compute configuration to use for an execution job.
     * Structure is documented below.
     * @return builder
     */
    inline def customEnvironmentSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.builder
      builder.customEnvironmentSpec(args(argsBuilder).build)

    /**
     * @param dataformRepositorySource The Dataform Repository containing the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def dataformRepositorySource(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobDataformRepositorySourceArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobDataformRepositorySourceArgs.builder
      builder.dataformRepositorySource(args(argsBuilder).build)

    /**
     * @param encryptionSpec Represents a customer-managed encryption key specification that can be applied to a Vertex AI resource.
     * Structure is documented below.
     * @return builder
     */
    inline def encryptionSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobEncryptionSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobEncryptionSpecArgs.builder
      builder.encryptionSpec(args(argsBuilder).build)

    /**
     * @param gcsNotebookSource The Cloud Storage uri for the input notebook.
     * Structure is documented below.
     * @return builder
     */
    inline def gcsNotebookSource(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobGcsNotebookSourceArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobGcsNotebookSourceArgs.builder
      builder.gcsNotebookSource(args(argsBuilder).build)

    /**
     * @param workbenchRuntime Configuration for a Workbench Instances-based environment.
     * @return builder
     */
    inline def workbenchRuntime(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobWorkbenchRuntimeArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobWorkbenchRuntimeArgs.builder
      builder.workbenchRuntime(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.Builder)
    /**
     * @param machineSpec Specification of a single machine.
     * Structure is documented below.
     * @return builder
     */
    inline def machineSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecArgs.builder
      builder.machineSpec(args(argsBuilder).build)

    /**
     * @param networkSpec Network spec.
     * Structure is documented below.
     * @return builder
     */
    inline def networkSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecNetworkSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecNetworkSpecArgs.builder
      builder.networkSpec(args(argsBuilder).build)

    /**
     * @param persistentDiskSpec Represents the spec of persistent disk options.
     * Structure is documented below.
     * @return builder
     */
    inline def persistentDiskSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecPersistentDiskSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecPersistentDiskSpecArgs.builder
      builder.persistentDiskSpec(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecArgs.Builder)
    /**
     * @param reservationAffinity A ReservationAffinity can be used to configure a Vertex AI resource (e.g., a DeployedModel) to draw its Compute Engine resources from a Shared Reservation, or exclusively from on-demand capacity.
     * Structure is documented below.
     * @return builder
     */
    inline def reservationAffinity(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecReservationAffinityArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestNotebookExecutionJobCustomEnvironmentSpecMachineSpecReservationAffinityArgs.builder
      builder.reservationAffinity(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.Builder)
    /**
     * @param pipelineJob An instance of a machine learning PipelineJob.
     * Structure is documented below.
     * @return builder
     */
    inline def pipelineJob(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.builder
      builder.pipelineJob(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder)
    /**
     * @param encryptionSpec Represents a customer-managed encryption key specification that can be applied to a Vertex AI resource.
     * Structure is documented below.
     * @return builder
     */
    inline def encryptionSpec(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobEncryptionSpecArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobEncryptionSpecArgs.builder
      builder.encryptionSpec(args(argsBuilder).build)

    /**
     * @param pscInterfaceConfig Configuration for PSC-I.
     * Structure is documented below.
     * @return builder
     */
    inline def pscInterfaceConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigArgs.builder
      builder.pscInterfaceConfig(args(argsBuilder).build)

    /**
     * @param runtimeConfig The runtime config of a PipelineJob.
     * Structure is documented below.
     * @return builder
     */
    inline def runtimeConfig(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobRuntimeConfigArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobRuntimeConfigArgs.builder
      builder.runtimeConfig(args(argsBuilder).build)

    /**
     * @param templateMetadatas (Output)
     * Pipeline template metadata if PipelineJob.template_uri is from supported template registry. Currently, the only supported registry is Artifact Registry.
     * Structure is documented below.
     * @return builder
     */
    inline def templateMetadatas(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobTemplateMetadataArgs.Builder]*):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobArgs.Builder =
      def argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobTemplateMetadataArgs.builder
      builder.templateMetadatas(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigArgs.Builder)
    /**
     * @param dnsPeeringConfigs DNS peering configurations. When specified, Vertex AI will attempt to configure DNS peering zones in the tenant project VPC to resolve the specified domains using the target network&#39;s Cloud DNS. The user must grant the dns.peer role to the Vertex AI Service Agent on the target project.
     * Structure is documented below.
     * @return builder
     */
    inline def dnsPeeringConfigs(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigDnsPeeringConfigArgs.Builder]*):
        com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestPipelineJobPscInterfaceConfigDnsPeeringConfigArgs.builder
      builder.dnsPeeringConfigs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.colab.inputs.ScheduleState.Builder)
    /**
     * @param createNotebookExecutionJobRequest Request for google_colab_notebook_execution.
     * Structure is documented below.
     * @return builder
     */
    inline def createNotebookExecutionJobRequest(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreateNotebookExecutionJobRequestArgs.builder
      builder.createNotebookExecutionJobRequest(args(argsBuilder).build)

    /**
     * @param createPipelineJobRequest Request message for PipelineService.CreatePipelineJob.
     * Structure is documented below.
     * @return builder
     */
    inline def createPipelineJobRequest(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.Builder]):
        com.pulumi.gcp.colab.inputs.ScheduleState.Builder =
      val argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleCreatePipelineJobRequestArgs.builder
      builder.createPipelineJobRequest(args(argsBuilder).build)

    /**
     * @param lastScheduledRunResponses Status of a scheduled run.
     * Structure is documented below.
     * @return builder
     */
    inline def lastScheduledRunResponses(args: Endofunction[com.pulumi.gcp.colab.inputs.ScheduleLastScheduledRunResponseArgs.Builder]*):
        com.pulumi.gcp.colab.inputs.ScheduleState.Builder =
      def argsBuilder = com.pulumi.gcp.colab.inputs.ScheduleLastScheduledRunResponseArgs.builder
      builder.lastScheduledRunResponses(args.map(_(argsBuilder).build)*)
