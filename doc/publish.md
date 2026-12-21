# Publish a release

Publish from a `release` branch, and fast-forward `main` to it once Maven Central serves
the release, so that `main` never names a version that cannot be downloaded yet.

1. Make the release commit on a `release` branch from `main`, and push it.
    1. Change only documents, on a `main` commit whose CI passed: CI does not run on `release`.
    1. If you publish `aws`, write its version in the examples of [README.md](../README.md).
    1. Replace "not released" in [CHANGELOG.md](../CHANGELOG.md) with the date.
1. Run the Publish workflow at https://github.com/ukiba/ko_pulumi/actions on `release`,
   for Maven Central, with each module whose version is not on Maven Central yet.
1. Press Publish at https://central.sonatype.com/publishing/deployments once the deployment is
   validated.
    1. If the validation fails, you can retry with the same version.
1. Wait until Maven Central serves each version, e.g. until
   https://repo1.maven.org/maven2/org/ukiba/ko_pulumi-aws_3/ lists `7.58.0.3`.
1. Move `main` to `release`, and tag each published module with `<module>/<version>`:

       git tag -a core/1.41.0.3 -m "Published to Maven Central" release &&
         git tag -a aws/7.58.0.3 -m "Published to Maven Central" release &&
         git push --atomic origin release:main core/1.41.0.3 aws/7.58.0.3

Publishing to Maven Central needs four organization secrets in GitHub:
`PUBLISH_PGP_SECRET_BASE64`, `PUBLISH_PGP_PASSPHRASE`, `SONATYPE_USERNAME` and `SONATYPE_PASSWORD`.


# Maven Central's monthly limits

[Sonatype limits](https://central.sonatype.org/publish/maven-central-publishing-limits/)
the total size, the number of files and the number of releases that an organization publishes
to Maven Central in a month.
The [Usage Center](https://central.sonatype.com/publishing/usage) shows the limits and the current usage.

1. Publishing all six modules once uploads about 49 MB in total, in 96 files.
1. Exceeding a limit starts a 30-day grace period.
1. The workflow keeps GitHub Packages as a fallback, because these limits could block a release.
    1. Installing from it needs a GitHub token, even for a public package
       ([GitHub's docs](https://docs.github.com/en/packages/learn-github-packages/about-permissions-for-github-packages)).
    1. To publish there, select GitHub Packages and the modules whose version is in neither
       repository, leave README.md as it is, and tag once the run succeeds,
       with "Published to GitHub Packages".
    1. If a version you publish to Maven Central already has a tag from a fallback, publish it only
       if nothing but documents changed since that tag, and leave that tag out of the tag
       commands. Otherwise raise `versionSuffix` in `build.mill` first.
