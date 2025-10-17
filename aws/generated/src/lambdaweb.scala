package org.ukiba.ko_pulumi
package aws

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object lambdaweb:
  /**
   * Manages an AWS Lambda Web function.
   * 
   * &gt; **Note:** This resource creates the web function only, with no revisions and no endpoints. The web function serves no traffic until you add revisions and endpoints. To add them, use the `aws.lambdaweb.FunctionRevision` and `aws.lambdaweb.FunctionEndpoint` resources.
   * 
   * &gt; **Note:** This resource uses the AWS Cloud Control API to create the resource, so requires the [`cloudformation:CreateResource` IAM permission](https://docs.aws.amazon.com/cloudcontrolapi/latest/userguide/security.html#security_iam_service-with-iam-id-based-policies-actions).
   */
  inline def Function(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.lambdaweb.FunctionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.lambdaweb.FunctionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, map =>
              if map.contains("Name") then map else map + ("Name" -> tagName))
      case None =>
    com.pulumi.aws.lambdaweb.Function(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Manages an AWS Lambda Web function endpoint. An endpoint exposes the web function over HTTPS and routes traffic to one or more revisions. */
  inline def FunctionEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.lambdaweb.FunctionEndpointArgs.builder
    com.pulumi.aws.lambdaweb.FunctionEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Manages an AWS Lambda Web function revision. A revision represents a specific version of the function code and configuration and is immutable (updating any attribute recreates the resource). */
  inline def FunctionRevision(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.lambdaweb.FunctionRevisionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.lambdaweb.FunctionRevisionArgs.builder
    com.pulumi.aws.lambdaweb.FunctionRevision(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object LambdawebFunctions:
    /**
     * &lt;!-- Copyright IBM Corp. 2014, 2026 --&gt;
     * &lt;!-- SPDX-License-Identifier: MPL-2.0 --&gt;
     * 
     * Provides details about an AWS Lambda Web function.
     */
    inline def getFunction(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.GetFunctionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.aws.lambdaweb.outputs.GetFunctionResult] =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.GetFunctionArgs.builder
      com.pulumi.aws.lambdaweb.LambdawebFunctions.getFunction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * &lt;!-- Copyright IBM Corp. 2014, 2026 --&gt;
     * &lt;!-- SPDX-License-Identifier: MPL-2.0 --&gt;
     * 
     * Provides details about an AWS Lambda Web function.
     */
    inline def getFunctionPlain(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.GetFunctionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.aws.lambdaweb.outputs.GetFunctionResult] =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.GetFunctionPlainArgs.builder
      com.pulumi.aws.lambdaweb.LambdawebFunctions.getFunctionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * &lt;!-- Copyright IBM Corp. 2014, 2026 --&gt;
     * &lt;!-- SPDX-License-Identifier: MPL-2.0 --&gt;
     * 
     * Provides details about an AWS Lambda Web function endpoint, including its HTTPS domain names.
     */
    inline def getFunctionEndpoint(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.GetFunctionEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.aws.lambdaweb.outputs.GetFunctionEndpointResult] =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.GetFunctionEndpointArgs.builder
      com.pulumi.aws.lambdaweb.LambdawebFunctions.getFunctionEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * &lt;!-- Copyright IBM Corp. 2014, 2026 --&gt;
     * &lt;!-- SPDX-License-Identifier: MPL-2.0 --&gt;
     * 
     * Provides details about an AWS Lambda Web function endpoint, including its HTTPS domain names.
     */
    inline def getFunctionEndpointPlain(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.GetFunctionEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.aws.lambdaweb.outputs.GetFunctionEndpointResult] =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.GetFunctionEndpointPlainArgs.builder
      com.pulumi.aws.lambdaweb.LambdawebFunctions.getFunctionEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Manages a resource-based policy for an AWS Lambda Web function. A resource policy attaches an IAM policy document directly to the function ARN, letting you grant or restrict who may reach the function&#39;s endpoints. A common use is locking a function down so that only a specific CloudFront distribution (or another trusted principal) can invoke it, keeping the raw endpoint domain from being reachable directly.
   * 
   * &gt; **Note:** A resource policy attaches to the parent web function only. Endpoint and revision ARNs (`.../endpoint/&lt;name&gt;`, `.../revision/&lt;id&gt;`) are not accepted.
   */
  inline def ResourcePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.lambdaweb.ResourcePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.lambdaweb.ResourcePolicyArgs.builder
    com.pulumi.aws.lambdaweb.ResourcePolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
