package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object apihub:
  /**
   * Addons are used to configure value-added services inside the API Hub.
   * 
   * To get more information about Addon, see:
   * 
   * * [API documentation](https://cloud.google.com/apigee/docs/reference/apis/apihub/rest/v1/projects.locations.addons)
   * * How-to Guides
   *     * [Manage add-ons](https://cloud.google.com/apigee/docs/apihub/manage-add-ons)
   *     * [Official Documentation](https://cloud.google.com/apigee/docs/apihub/what-is-api-hub)
   */
  inline def Addon(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.AddonArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.AddonArgs.builder
    com.pulumi.gcp.apihub.Addon(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ApiHubInstance represents the instance resources of the API Hub.
   * Currently, only one ApiHub instance is allowed for each project.
   * Currently, updation/deletion of ApiHub instance is not allowed.
   */
  inline def ApiHubInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.ApiHubInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.ApiHubInstanceArgs.builder
    com.pulumi.gcp.apihub.ApiHubInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Description */
  inline def Curation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.CurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.CurationArgs.builder
    com.pulumi.gcp.apihub.Curation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Host project registration refers to the registration of a Google cloud project with API hub as a host project.
   * This is the project where API hub is provisioned.
   * It acts as the consumer project for the API hub instance provisioned.
   * Multiple runtime projects can be attached to the host project and these attachments define the scope of API hub.
   */
  inline def HostProjectRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.HostProjectRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.HostProjectRegistrationArgs.builder
    com.pulumi.gcp.apihub.HostProjectRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** A plugin resource in the API hub. */
  inline def Plugin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.PluginArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.PluginArgs.builder
    com.pulumi.gcp.apihub.Plugin(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Description */
  inline def PluginInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.PluginInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.PluginInstanceArgs.builder
    com.pulumi.gcp.apihub.PluginInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Runtime project attachment represents an attachment from the runtime project to the host project. API Hub looks for deployments in the attached runtime projects and creates corresponding resources in API Hub for the discovered deployments. */
  inline def RuntimeProjectAttachment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.apihub.RuntimeProjectAttachmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.apihub.RuntimeProjectAttachmentArgs.builder
    com.pulumi.gcp.apihub.RuntimeProjectAttachment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
