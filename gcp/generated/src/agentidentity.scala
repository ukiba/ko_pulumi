package org.ukiba.ko_pulumi
package gcp

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object agentidentity:
  object AgentidentityFunctions:
    /** Retrieves the current IAM policy data for authprovider */
    inline def getAuthProviderIamPolicy(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.GetAuthProviderIamPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.gcp.agentidentity.outputs.GetAuthProviderIamPolicyResult] =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.GetAuthProviderIamPolicyArgs.builder
      com.pulumi.gcp.agentidentity.AgentidentityFunctions.getAuthProviderIamPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /** Retrieves the current IAM policy data for authprovider */
    inline def getAuthProviderIamPolicyPlain(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.GetAuthProviderIamPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.gcp.agentidentity.outputs.GetAuthProviderIamPolicyResult] =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.GetAuthProviderIamPolicyPlainArgs.builder
      com.pulumi.gcp.agentidentity.AgentidentityFunctions.getAuthProviderIamPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An AuthProvider resource in Agent Identity to manage cloud authentication delegation.
   * 
   * &gt; **Note:**  All arguments marked as write-only values will not be stored in the state: `auth_provider_type_params.three_legged_oauth.client_secret_wo`, `auth_provider_type_params.two_legged_oauth.client_secret_wo`.
   * Read more about Write-only Arguments.
   */
  inline def AuthProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.agentidentity.AuthProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.agentidentity.AuthProviderArgs.builder
    com.pulumi.gcp.agentidentity.AuthProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## This resource supports User Project Overrides.
   * 
   * -
   * 
   * # IAM policy for Agent Identity AuthProvider
   * 
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## Import
   * 
   * For all import syntaxes, the &#34;resource in question&#34; can take any of the following forms:
   * 
   * * projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * * {{project}}/{{location}}/{{auth_provider_id}}
   * * {{location}}/{{auth_provider_id}}
   * * {{auth_provider_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Agent Identity authprovider IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:agentidentity/authProviderIamBinding:AuthProviderIamBinding editor projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def AuthProviderIamBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs.builder
    com.pulumi.gcp.agentidentity.AuthProviderIamBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## This resource supports User Project Overrides.
   * 
   * -
   * 
   * # IAM policy for Agent Identity AuthProvider
   * 
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## Import
   * 
   * For all import syntaxes, the &#34;resource in question&#34; can take any of the following forms:
   * 
   * * projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * * {{project}}/{{location}}/{{auth_provider_id}}
   * * {{location}}/{{auth_provider_id}}
   * * {{auth_provider_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Agent Identity authprovider IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:agentidentity/authProviderIamMember:AuthProviderIamMember editor projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def AuthProviderIamMember(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs.builder
    com.pulumi.gcp.agentidentity.AuthProviderIamMember(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## This resource supports User Project Overrides.
   * 
   * -
   * 
   * # IAM policy for Agent Identity AuthProvider
   * 
   * Three different resources help you manage your IAM policy for Agent Identity AuthProvider. Each of these resources serves a different use case:
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Authoritative. Sets the IAM policy for the authprovider and replaces any existing policy already attached.
   * * `gcp.agentidentity.AuthProviderIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the authprovider are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.agentidentity.AuthProviderIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the authprovider are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.agentidentity.AuthProviderIamPolicy`: Retrieves the IAM policy for the authprovider
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamPolicy` **cannot** be used in conjunction with `gcp.agentidentity.AuthProviderIamBinding` and `gcp.agentidentity.AuthProviderIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.agentidentity.AuthProviderIamBinding` resources **can be** used in conjunction with `gcp.agentidentity.AuthProviderIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.agentidentity.AuthProviderIamPolicy
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.organizations.OrganizationsFunctions;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyArgs;
   * import com.pulumi.gcp.organizations.inputs.GetIAMPolicyBindingArgs;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicy;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         final var admin = OrganizationsFunctions.getIAMPolicy(GetIAMPolicyArgs.builder()
   *             .bindings(GetIAMPolicyBindingArgs.builder()
   *                 .role("roles/agentidentity.viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new AuthProviderIamPolicy("policy", AuthProviderIamPolicyArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBinding;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var binding = new AuthProviderIamBinding("binding", AuthProviderIamBindingArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.agentidentity.AuthProviderIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMember;
   * import com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs;
   * import java.util.ArrayList;
   * import java.util.Arrays;
   * import java.util.Map;
   * import java.io.File;
   * import java.nio.file.Files;
   * import java.nio.file.Paths;
   * 
   * public class App }{{@code
   *     public static void main(String[] args) }{{@code
   *         Pulumi.run(App::stack);
   *     }}{@code
   * 
   *     public static void stack(Context ctx) }{{@code
   *         var member = new AuthProviderIamMember("member", AuthProviderIamMemberArgs.builder()
   *             .project(default_.get("project"))
   *             .location(default_.get("location"))
   *             .authProviderId(default_.get("authProviderId"))
   *             .role("roles/agentidentity.viewer")
   *             .member("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## Import
   * 
   * For all import syntaxes, the &#34;resource in question&#34; can take any of the following forms:
   * 
   * * projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * * {{project}}/{{location}}/{{auth_provider_id}}
   * * {{location}}/{{auth_provider_id}}
   * * {{auth_provider_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Agent Identity authprovider IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_agent_identity_auth_provider_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}} roles/agentidentity.viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:agentidentity/authProviderIamPolicy:AuthProviderIamPolicy editor projects/{{project}}/locations/{{location}}/authProviders/{{auth_provider_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def AuthProviderIamPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.agentidentity.AuthProviderIamPolicyArgs.builder
    com.pulumi.gcp.agentidentity.AuthProviderIamPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
