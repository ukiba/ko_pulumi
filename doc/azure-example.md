# Azure example

Serve a static website from an Azure storage account

```scala
import com.pulumi.azurenative.storage.enums.Kind
import org.ukiba.ko_pulumi.azurenative.{resources, storage}
import org.ukiba.ko_pulumi.azurenative.syntax.all.*
import org.ukiba.ko_pulumi.KoPulumiConf

@main def run() = com.pulumi.Pulumi.run: ctx =>
  // propagate the logical name (`website`) to the Name tag;
  // Pulumi generates the storage account's name, which must be unique across Azure
  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll.copy(defaultProtect = Some(true))

  val group = resources.ResourceGroup("website")()

  val account = storage.StorageAccount("website"):
    _ .resourceGroupName(group.name)
      .kind(Kind.StorageV2)
      .sku(_.name("Standard_LRS"))

  // anyone can read files in `$web` through the website endpoint,
  // even when anonymous access on the account is turned off
  val website = storage.StorageAccountStaticWebsite("website"):
    _ .resourceGroupName(group.name)
      .accountName(account.name)
      .indexDocument("index.html")
```

1. The site is empty until `index.html` is uploaded to the account's `$web` container.
1. [StorageSuite](../azure-native/test/src/StorageSuite.scala) deploys a resource group and
   a storage account to an emulator, but not the static website.

## Run

    pulumi stack init dev
    pulumi config set azure-native:location japaneast
    pulumi up

1. `pulumi up` needs
   [Azure credentials](https://www.pulumi.com/registry/packages/azure-native/installation-configuration/).
1. `pulumi destroy` refuses to delete the protected resources. To delete them, run

       pulumi state unprotect --all
       pulumi destroy
