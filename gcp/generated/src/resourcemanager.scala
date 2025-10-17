package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object resourcemanager:
  /**
   * A Boundary is a collection of projects defined by filtering criteria on an
   * organization or a folder. Descendant projects are dynamically included in the
   * Boundary based on the configured resource filter.
   * 
   * Membership is recomputed asynchronously, so the projects inside a Boundary
   * are not necessarily settled by the time the apply returns.
   * 
   * To get more information about Boundary, see:
   * 
   * * [API documentation](https://cloud.google.com/resource-manager/reference/rest/v3/organizations.boundaries)
   * * How-to Guides
   *     * [Official Documentation](https://cloud.google.com/resource-manager/docs/boundaries)
   */
  inline def Boundary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.resourcemanager.BoundaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.resourcemanager.BoundaryArgs.builder
    com.pulumi.gcp.resourcemanager.Boundary(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A BoundaryConfig defines the common configuration for all Boundaries under a
   * parent Organization or Folder, such as the partitioning tag key.
   * 
   * A BoundaryConfig is a singleton: exactly one exists per parent and it cannot
   * be created or deleted through the API, only read and updated. Applying this
   * resource updates the existing BoundaryConfig. Destroying it clears the
   * `tagKey` field, returning the BoundaryConfig to its unconfigured state.
   * 
   * The service rejects *any* write to a BoundaryConfig, including a no-op one,
   * once at least one Boundary exists under the same parent
   * (`FAILED_PRECONDITION`). In practice that means the BoundaryConfig must be
   * fully configured before the first Boundary is created and must be the last
   * thing destroyed. Reference `google_resource_manager_boundary_config.&lt;name&gt;.tag_key`
   * in each `gcp.resourcemanager.Boundary`&#39;s `tag_filter.tag_key` (or use
   * `dependsOn`) so Terraform orders both the create and the destroy correctly.
   * 
   * To get more information about BoundaryConfig, see:
   * 
   * * [API documentation](https://cloud.google.com/resource-manager/reference/rest/v3/organizations.boundaryConfig)
   * * How-to Guides
   *     * [Official Documentation](https://cloud.google.com/resource-manager/docs/boundaries)
   */
  inline def BoundaryConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.resourcemanager.BoundaryConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.resourcemanager.BoundaryConfigArgs.builder
    com.pulumi.gcp.resourcemanager.BoundaryConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An app-enabled folder is a folder within the Google Cloud resource hierarchy that has been configured for application management. This folder lets you define and manage App Hub applications. These applications are functional groupings of services and workloads that span multiple projects within that folder and its descendant projects.
   * 
   * To get more information about Capability, see:
   * 
   * * [API documentation](https://docs.cloud.google.com/resource-manager/reference/rest)
   * * How-to Guides
   *     * [Official Documentation](https://docs.cloud.google.com/resource-manager/docs/manage-applications)
   */
  inline def Capability(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.resourcemanager.CapabilityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.resourcemanager.CapabilityArgs.builder
    com.pulumi.gcp.resourcemanager.Capability(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Capability configs define the enabled capabilities and their scope of
   * enforcement for folders, organizations, or projects within the resource hierarchy.
   * 
   * To get more information about CapabilityConfig, see:
   * 
   * * [API documentation](https://docs.cloud.google.com/resource-manager/reference/rest)
   * * How-to Guides
   *     * [Official Documentation](https://docs.cloud.google.com/resource-manager/docs/manage-applications)
   */
  inline def CapabilityConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.resourcemanager.CapabilityConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.resourcemanager.CapabilityConfigArgs.builder
    com.pulumi.gcp.resourcemanager.CapabilityConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Lien represents an encumbrance on the actions that can be performed on a resource.
   * 
   * To get more information about Lien, see:
   * 
   * * [API documentation](https://docs.cloud.google.com/resource-manager/reference/rest)
   * * How-to Guides
   *     * [Create a Lien](https://docs.cloud.google.com/resource-manager/docs/project-liens)
   */
  inline def Lien(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.resourcemanager.LienArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.resourcemanager.LienArgs.builder
    com.pulumi.gcp.resourcemanager.Lien(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
