package org.ukiba.ko_pulumi
package azurenative

object enterpriseknowledgegraph_ext:
  extension (builder: com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraphArgs.Builder)
    /**
     * @param properties The set of properties specific to EnterpriseKnowledgeGraph resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.enterpriseknowledgegraph.inputs.EnterpriseKnowledgeGraphPropertiesArgs.Builder]):
        com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.enterpriseknowledgegraph.inputs.EnterpriseKnowledgeGraphPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Gets or sets the SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.enterpriseknowledgegraph.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.enterpriseknowledgegraph.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
