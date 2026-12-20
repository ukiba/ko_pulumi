package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object kubernetesruntime:
  /**
   * A BgpPeer resource for an Arc connected cluster (Microsoft.Kubernetes/connectedClusters)
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   */
  inline def BgpPeer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesruntime.BgpPeerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesruntime.BgpPeerArgs.builder
    com.pulumi.azurenative.kubernetesruntime.BgpPeer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object KubernetesruntimeFunctions:
    /**
     * Get a BgpPeer
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getBgpPeer(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetBgpPeerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesruntime.outputs.GetBgpPeerResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetBgpPeerArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getBgpPeer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BgpPeer
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getBgpPeerPlain(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetBgpPeerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesruntime.outputs.GetBgpPeerResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetBgpPeerPlainArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getBgpPeerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LoadBalancer
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getLoadBalancer(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetLoadBalancerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesruntime.outputs.GetLoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetLoadBalancerArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getLoadBalancer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LoadBalancer
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getLoadBalancerPlain(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetLoadBalancerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesruntime.outputs.GetLoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetLoadBalancerPlainArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getLoadBalancerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ServiceResource
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getService(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesruntime.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetServiceArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ServiceResource
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getServicePlain(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesruntime.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetServicePlainArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a StorageClassResource
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getStorageClass(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetStorageClassArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesruntime.outputs.GetStorageClassResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetStorageClassArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getStorageClass(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StorageClassResource
     * 
     * Uses Azure REST API version 2024-03-01.
     */
    inline def getStorageClassPlain(args: Endofunction[com.pulumi.azurenative.kubernetesruntime.inputs.GetStorageClassPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesruntime.outputs.GetStorageClassResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesruntime.inputs.GetStorageClassPlainArgs.builder
      com.pulumi.azurenative.kubernetesruntime.KubernetesruntimeFunctions.getStorageClassPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A LoadBalancer resource for an Arc connected cluster (Microsoft.Kubernetes/connectedClusters)
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   */
  inline def LoadBalancer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesruntime.LoadBalancerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesruntime.LoadBalancerArgs.builder
    com.pulumi.azurenative.kubernetesruntime.LoadBalancer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Service resource for an Arc connected cluster (Microsoft.Kubernetes/connectedClusters)
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   */
  inline def Service(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesruntime.ServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesruntime.ServiceArgs.builder
    com.pulumi.azurenative.kubernetesruntime.Service(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A StorageClass resource for an Arc connected cluster (Microsoft.Kubernetes/connectedClusters)
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   */
  inline def StorageClass(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesruntime.StorageClassArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesruntime.StorageClassArgs.builder
    com.pulumi.azurenative.kubernetesruntime.StorageClass(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
