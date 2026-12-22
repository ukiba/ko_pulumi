# GCP example

Serve a static website from a public Cloud Storage bucket

```scala
import org.ukiba.ko_pulumi.gcp.storage
import org.ukiba.ko_pulumi.gcp.syntax.all.*
import org.ukiba.ko_pulumi.KoPulumiConf

@main def run() = com.pulumi.Pulumi.run: ctx =>
  // a bucket name must be unique across GCP, so Pulumi generates it from the logical name
  given KoPulumiConf = KoPulumiConf(defaultProtect = Some(true))

  val bucket = storage.Bucket("website"):
    _ .location("US")
      .uniformBucketLevelAccess(true)
      .website:
        _.mainPageSuffix("index.html")

  // let everyone read the objects
  val publicRead = storage.BucketIAMMember("website-public-read"):
    _ .bucket(bucket.name)
      .role("roles/storage.objectViewer")
      .member("allUsers")
```

1. The site is empty until `index.html` is uploaded to the bucket.
1. `https://storage.googleapis.com/<bucket>/index.html` serves the page. The bucket root serves it only
   through a custom domain, which this program does not set up
   ([Google's docs](https://docs.cloud.google.com/storage/docs/static-website#tip-api)).
1. [StaticWebsiteSuite](../gcp/test/src/StaticWebsiteSuite.scala) deploys the same resources
   to an emulator.

## Run

    pulumi stack init dev
    pulumi config set gcp:project <project>
    pulumi up

1. `pulumi up` needs
   [GCP credentials](https://www.pulumi.com/registry/packages/gcp/installation-configuration/).
1. `pulumi destroy` refuses to delete the protected resources.
   To delete them, empty the bucket and run

       pulumi state unprotect --all
       pulumi destroy
