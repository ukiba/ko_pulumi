package org.ukiba.ko_pulumi
package gcp

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object designcenter:
  /** Application Design Center Application. */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.designcenter.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.designcenter.ApplicationArgs.builder
    com.pulumi.gcp.designcenter.Application(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DesigncenterFunctions:
    /** Retrieves the current IAM policy data for space */
    inline def getSpaceIamPolicy(args: Endofunction[com.pulumi.gcp.designcenter.inputs.GetSpaceIamPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.gcp.designcenter.outputs.GetSpaceIamPolicyResult] =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.GetSpaceIamPolicyArgs.builder
      com.pulumi.gcp.designcenter.DesigncenterFunctions.getSpaceIamPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /** Retrieves the current IAM policy data for space */
    inline def getSpaceIamPolicyPlain(args: Endofunction[com.pulumi.gcp.designcenter.inputs.GetSpaceIamPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.gcp.designcenter.outputs.GetSpaceIamPolicyResult] =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.GetSpaceIamPolicyPlainArgs.builder
      com.pulumi.gcp.designcenter.DesigncenterFunctions.getSpaceIamPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Space is a top level resource for managing teams building applications
   * through Application Design Center.
   * 
   * To get more information about Space, see:
   * 
   * * [API documentation](https://cloud.google.com/application-design-center/docs/reference/rest/v1/projects.locations.spaces)
   * * How-to Guides
   *     * [Application Design Center Overview](https://cloud.google.com/application-design-center/docs/overview)
   * 
   * &gt; **Note:** The project must have application management enabled (an App Hub
   * management project), and only one Space is allowed per region within a
   * management project. See
   * [Set up Application Design Center](https://cloud.google.com/application-design-center/docs/setup).
   */
  inline def Space(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.designcenter.SpaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.designcenter.SpaceArgs.builder
    com.pulumi.gcp.designcenter.Space(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * # IAM policy for Application Design Center Space
   * 
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * * projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * * {{project}}/{{location}}/{{space_id}}
   * * {{location}}/{{space_id}}
   * * {{space_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Application Design Center space IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:designcenter/spaceIamBinding:SpaceIamBinding editor projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def SpaceIamBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.designcenter.SpaceIamBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.designcenter.SpaceIamBindingArgs.builder
    com.pulumi.gcp.designcenter.SpaceIamBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * # IAM policy for Application Design Center Space
   * 
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * * projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * * {{project}}/{{location}}/{{space_id}}
   * * {{location}}/{{space_id}}
   * * {{space_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Application Design Center space IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:designcenter/spaceIamMember:SpaceIamMember editor projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def SpaceIamMember(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.designcenter.SpaceIamMemberArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.designcenter.SpaceIamMemberArgs.builder
    com.pulumi.gcp.designcenter.SpaceIamMember(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * # IAM policy for Application Design Center Space
   * 
   * Three different resources help you manage your IAM policy for Application Design Center Space. Each of these resources serves a different use case:
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Authoritative. Sets the IAM policy for the space and replaces any existing policy already attached.
   * * `gcp.designcenter.SpaceIamBinding`: Authoritative for a given role. Updates the IAM policy to grant a role to a list of members. Other roles within the IAM policy for the space are preserved. Members added outside of Terraform for the same role will be detected as drift and removed on the next `pulumi up`.
   * * `gcp.designcenter.SpaceIamMember`: Non-authoritative. Updates the IAM policy to grant a role to a new member. Other members for the role for the space are preserved. Members added outside of Terraform will **not** be detected as drift.
   * 
   * A data source can be used to retrieve policy data in advent you do not need creation
   * 
   * * `gcp.designcenter.SpaceIamPolicy`: Retrieves the IAM policy for the space
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamPolicy` **cannot** be used in conjunction with `gcp.designcenter.SpaceIamBinding` and `gcp.designcenter.SpaceIamMember` or they will fight over what your policy should be.
   * 
   * &gt; **Note:** `gcp.designcenter.SpaceIamBinding` resources **can be** used in conjunction with `gcp.designcenter.SpaceIamMember` resources **only if** they do not grant privilege to the same role.
   * 
   * ## gcp.designcenter.SpaceIamPolicy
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
   * import com.pulumi.gcp.designcenter.SpaceIamPolicy;
   * import com.pulumi.gcp.designcenter.SpaceIamPolicyArgs;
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
   *                 .role("roles/viewer")
   *                 .members("user:jane}{@literal @}{@code example.com")
   *                 .build())
   *             .build());
   * 
   *         var policy = new SpaceIamPolicy("policy", SpaceIamPolicyArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .policyData(admin.policyData())
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamBinding
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamBinding;
   * import com.pulumi.gcp.designcenter.SpaceIamBindingArgs;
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
   *         var binding = new SpaceIamBinding("binding", SpaceIamBindingArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
   *             .members("user:jane}{@literal @}{@code example.com")
   *             .build());
   * 
   *     }}{@code
   * }}{@code
   * }
   * </pre>
   * 
   * ## gcp.designcenter.SpaceIamMember
   * 
   * <pre>
   * {@code
   * package generated_program;
   * 
   * import com.pulumi.Context;
   * import com.pulumi.Pulumi;
   * import com.pulumi.core.Output;
   * import com.pulumi.gcp.designcenter.SpaceIamMember;
   * import com.pulumi.gcp.designcenter.SpaceIamMemberArgs;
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
   *         var member = new SpaceIamMember("member", SpaceIamMemberArgs.builder()
   *             .project(example.get("project"))
   *             .location(example.get("location"))
   *             .spaceId(example.get("spaceId"))
   *             .role("roles/viewer")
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
   * * projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * * {{project}}/{{location}}/{{space_id}}
   * * {{location}}/{{space_id}}
   * * {{space_id}}
   * 
   * Any variables not passed in the import command will be taken from the provider configuration.
   * 
   * Application Design Center space IAM resources can be imported using the resource identifiers, role, and member.
   * 
   * IAM member imports use space-delimited identifiers: the resource in question, the role, and the member identity, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_member.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer user:jane{@literal @}example.com&#34;
   * ```
   * 
   * IAM binding imports use space-delimited identifiers: the resource in question and the role, e.g.
   * ```sh
   * \$ terraform import google_design_center_space_iam_binding.editor &#34;projects/{{project}}/locations/{{location}}/spaces/{{space_id}} roles/viewer&#34;
   * ```
   * 
   * IAM policy imports use the identifier of the resource in question, e.g.
   * ```sh
   * \$ pulumi import gcp:designcenter/spaceIamPolicy:SpaceIamPolicy editor projects/{{project}}/locations/{{location}}/spaces/{{space_id}}
   * ```
   * 
   * &gt; **Custom Roles** If you&#39;re importing a IAM resource with a custom role, make sure to use the
   *  full name of the custom role, e.g. `[projects/my-project|organizations/my-org]/roles/my-custom-role`.
   */
  inline def SpaceIamPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.designcenter.SpaceIamPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.designcenter.SpaceIamPolicyArgs.builder
    com.pulumi.gcp.designcenter.SpaceIamPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
