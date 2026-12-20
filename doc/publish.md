# Publish a release

Publishing to Maven Central needs four organization secrets in GitHub:
`PUBLISH_PGP_SECRET_BASE64`, `PUBLISH_PGP_PASSPHRASE`, `SONATYPE_USERNAME` and `SONATYPE_PASSWORD`.

1. Open https://github.com/ukiba/ko_pulumi/actions
1. Publish → Run workflow
    1. Select Maven Central or GitHub Packages.
    1. Check the modules whose version is not in that repository yet.
       Every provider depends on `core`: check `core` too if its version is not there yet.
1. For Maven Central, open https://central.sonatype.com/publishing/deployments
    1. Wait until the deployment is validated, then press Publish.
       You cannot change or delete a published version.
    1. If the validation failed, or the deployment holds something wrong, press Drop,
       fix the cause and run the workflow again. You can retry with the same version.
1. If you published `aws` to Maven Central, write its version in the examples of
   [README.md](../README.md) once it can be downloaded.
1. If [CHANGELOG.md](../CHANGELOG.md) says "not released" for the version,
   replace that with the date.

To publish a version to both repositories, run the workflow twice on the same commit.
Otherwise the same version can have different contents or dependencies in each repository.


# Maven Central's monthly limits

Maven Central limits the files, the bytes and the releases that an organization publishes in a month
([limits](https://central.sonatype.org/publish/maven-central-publishing-limits/)).
The Usage Center in the Portal shows the limits and the current usage.

1. Publishing all six modules once uploads 96 files, about 49 MB in total.
   aws, gcp and azure-native make up most of it.
1. Exceeding a limit starts a 30-day grace period.
1. The workflow keeps GitHub Packages as a fallback, because these limits could block a release.
   `README.md` leaves it out, because downloading from it requires a GitHub token.
