# TODO

1. Add `azure.test`, which deploys a resource group to
   [Floci Azure](https://github.com/floci-io/floci-az), once the macOS `pulumi-resource-azure`
   plugin is built with the Go 1.27 toolchain or later.
    1. The plugin connects to the emulator over HTTPS only, so it must trust the emulator's CA:
       azurerm builds the metadata URL as `"https://" + metadataHost`
       ([provider.go](https://github.com/hashicorp/terraform-provider-azurerm/blob/main/internal/provider/provider.go)).
    1. On macOS, a plugin built with an older Go ignores `SSL_CERT_FILE` and trusts only the
       Keychain, which the test would have to change
       ([`SystemCertPool`](https://github.com/golang/go/blob/master/src/crypto/x509/cert_pool.go)).
       The darwin-arm64 plugin of pulumi-azure 6.40.2 is built with Go 1.26.10.
        1. `go version ~/.pulumi/plugins/resource-azure-v<version>/pulumi-resource-azure`
           prints the Go version of an installed plugin.
    1. The test passes the plugin `GODEBUG=x509sslcertoverrideplatform=1`: a plugin whose `go.mod`
       declares an older Go keeps ignoring `SSL_CERT_FILE` on macOS without it
       ([GODEBUG defaults](https://go.dev/doc/godebug#default)).
    1. The test then starts the emulator with `FLOCI_AZ_TLS_ENABLED=true`, reads its CA from
       `GET /_floci/tls-cert`, and passes `pulumi` an `SSL_CERT_FILE` that holds that CA besides
       the public roots, which `pulumi` needs to download the plugin.
       [Floci Azure's Terraform guide](https://github.com/floci-io/floci-az/blob/main/docs/terraform.md)
       gives the provider settings.
        1. Is `SSL_CERT_FILE` enough on Linux, where every Go version reads it? Not run yet.
