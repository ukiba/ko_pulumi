# TODO

1. Run `StorageSuite` of `azure-native.test` on macOS as well as Linux, once the plugin
   `pulumi-resource-azure-native` is built with the Go 1.27 toolchain or later.
    1. On macOS and Windows, a plugin built with an older Go ignores `SSL_CERT_DIR`, by which the
       test makes it trust the emulator's CA, and trusts only the system's certificate store
       ([`SystemCertPool`](https://github.com/golang/go/blob/master/src/crypto/x509/cert_pool.go)).
        1. The darwin-arm64 plugin of pulumi-azure-native 3.32.2 is built with Go 1.26.10.
            1. `go version ~/.pulumi/plugins/resource-azure-native-v<version>/pulumi-resource-*`
               prints the Go version of an installed plugin.
    1. Pass the plugin `GODEBUG=x509sslcertoverrideplatform=1` then: a plugin whose `go.mod`
       declares an older Go keeps ignoring `SSL_CERT_DIR` on macOS without it
       ([GODEBUG defaults](https://go.dev/doc/godebug#default)).
    1. How does the test give `pulumi` the public roots, which it needs to download the plugin?
       On macOS, a program built with Go 1.27 that gets only `SSL_CERT_DIR` trusts only the
       certificates there ([no default paths](https://github.com/golang/go/blob/go1.27.0/src/crypto/x509/root_darwin.go)).

1. Make `KoPulumiConf` propagate the logical name to the physical name in azure-native.
    1. The generator sets only a setting called `name`, which 365 of the 2,289 resources have.
       Others use their own setting, such as `accountName` of `storage.StorageAccount`,
       so Pulumi generates their physical names.
    1. `name` can also mean the parent: in `web.WebAppApplicationSettings` it is the app's name.
       When the program omits it, the logical name is used instead of pulumi-java reporting
       the missing property.
    1. Which setting names the resource itself? `resourceGroupName` does in
       `resources.ResourceGroup`, but names the parent group in most other resources.

1. Support Kubernetes: add a `kubernetes` module that wraps
   [pulumi-kubernetes](https://github.com/pulumi/pulumi-kubernetes).
   The generator needs these changes, according to `com.pulumi:kubernetes:4.35.1`:
    1. It names each file and object by the last package component,
       and refuses packages that share one.
        1. `v1` is the last component of 21 packages, such as `apps.v1` and `core.v1`.
    1. It generates no method for a subclass of `ComponentResource`, such as `helm.v4.Chart`.
    1. `KoPulumiConf` cannot propagate the logical name, since the physical name is the nested
       `metadata.name`.

1. Try letting `s3.Bucket("website")` omit the `()` that Scala requires after it: the settings are
   a second parameter list, whose default value does not make the list itself optional.
    1. Generate overloads without that list only for the resources whose settings are all optional,
       about 250 of the 1,800 in AWS.
        1. The pulumi-java constructors of those resources take `@Nullable` args.
        1. The other resources keep the `()`: `iam.Role("app")` would look complete,
           but fail at run time because the role has no `assumeRolePolicy`.
    1. In a small model with Scala 3.9.0 and 3.10.1, these overloads compile together, each with and
       without `resourceOptions`: no second list, `()`, and `(args)`.
        1. Existing calls with `()` still compile.
        1. The overloads need `@targetName`, since some have the same erased signature.
        1. No parameter can have a default value, since only one overload may define defaults.
    1. How much do the overloads add to the compile time and the jar size?
