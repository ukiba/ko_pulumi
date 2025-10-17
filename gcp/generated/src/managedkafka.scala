package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object managedkafka:
  /**
   * A Managed Service for Apache Kafka ACL. Apache Kafka is a trademark owned by the Apache Software Foundation.
   * 
   * &gt; **Warning:** `gcp.managedkafka.Acl` cannot be used in conjunction with
   * `gcp.managedkafka.AclBinding` for the same ACL (same `cluster` and
   * `aclId`), or they will fight over which ACL entries are set.
   * `gcp.managedkafka.Acl` is authoritative: on every apply it replaces
   * the full `aclEntries` list, removing any entry added by a
   * `gcp.managedkafka.AclBinding`.
   */
  inline def Acl(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.AclArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.AclArgs.builder
    com.pulumi.gcp.managedkafka.Acl(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single grant (principal, operation, permission type and host) on a
   * Managed Service for Apache Kafka ACL. Unlike `gcp.managedkafka.Acl`,
   * whose `Update` call (`UpdateAcl`) replaces the entire `aclEntries` list,
   * this resource adds and removes exactly one entry via the `AddAclEntry` and
   * `RemoveAclEntry` RPCs, so multiple independently-managed Terraform
   * configurations can each own one grant on the same ACL without clobbering
   * each other&#39;s entries on `apply`. Apache Kafka is a trademark owned by the
   * Apache Software Foundation.
   * 
   * To get more information about AclBinding, see:
   * 
   * * [API documentation](https://cloud.google.com/managed-service-for-apache-kafka/docs/reference/rest/v1/projects.locations.clusters.acls/addAclEntry)
   * 
   * &gt; **Warning:** `gcp.managedkafka.AclBinding` cannot be used in conjunction with
   * `gcp.managedkafka.Acl` for the same ACL (same `cluster` and
   * `aclId`), or they will fight over which ACL entries are set.
   * `gcp.managedkafka.Acl` is authoritative and will remove any entry
   * managed by this resource on its next apply. Multiple
   * `gcp.managedkafka.AclBinding` resources on the same ACL are safe.
   */
  inline def AclBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.AclBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.AclBindingArgs.builder
    com.pulumi.gcp.managedkafka.AclBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** A Managed Service for Apache Kafka cluster. Apache Kafka is a trademark owned by the Apache Software Foundation. */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.ClusterArgs.builder
    com.pulumi.gcp.managedkafka.Cluster(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** A Managed Service for Kafka Connect cluster. */
  inline def ConnectCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.ConnectClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.ConnectClusterArgs.builder
    com.pulumi.gcp.managedkafka.ConnectCluster(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** A Managed Service for Kafka Connect Connectors. */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.ConnectorArgs.builder
    com.pulumi.gcp.managedkafka.Connector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** A Managed Service for Apache Kafka topic. Apache Kafka is a trademark owned by the Apache Software Foundation. */
  inline def Topic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.managedkafka.TopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.managedkafka.TopicArgs.builder
    com.pulumi.gcp.managedkafka.Topic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
