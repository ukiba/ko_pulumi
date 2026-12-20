package org.ukiba.ko_pulumi
package azurenative

object extendedlocation_ext:
  extension (builder: com.pulumi.azurenative.extendedlocation.CustomLocationArgs.Builder)
    /**
     * @param authentication This is optional input that contains the authentication that should be used to generate the namespace.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.CustomLocationPropertiesAuthenticationArgs.Builder]):
        com.pulumi.azurenative.extendedlocation.CustomLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.CustomLocationPropertiesAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.extendedlocation.CustomLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.extendedlocation.ResourceSyncRuleArgs.Builder)
    /**
     * @param selector A label selector is composed of two parts, matchLabels and matchExpressions. The first part, matchLabels is a map of {key,value} pairs. A single {key,value} in the matchLabels map is equivalent to an element of matchExpressions, whose key field is &#39;key&#39;, the operator is &#39;In&#39;, and the values array contains only &#39;value&#39;. The second part, matchExpressions is a list of resource selector requirements. Valid operators include In, NotIn, Exists, and DoesNotExist. The values set must be non-empty in the case of In and NotIn. The values set must be empty in the case of Exists and DoesNotExist. All of the requirements, from both matchLabels and matchExpressions must all be satisfied in order to match.
     * @return builder
     */
    inline def selector(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.ResourceSyncRulePropertiesSelectorArgs.Builder]):
        com.pulumi.azurenative.extendedlocation.ResourceSyncRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.ResourceSyncRulePropertiesSelectorArgs.builder
      builder.selector(args(argsBuilder).build)
