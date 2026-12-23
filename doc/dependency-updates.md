# Dependency updates

Two bots open pull requests for dependency updates:

1. [Scala Steward](#scala-steward) updates mill and the Maven dependencies in `build.mill`.
1. [Dependabot](#dependabot) updates the emulators' images,
   which `test/resources/Containerfile` of `aws`, `gcp` and `azure-native` names.

## Scala Steward

[scala-steward.yml](../.github/workflows/scala-steward.yml) runs Scala Steward on Mondays.
It opens a pull request for each dependency update, and one for all `com.pulumi` updates
with the wrappers generated, as [.scala-steward.conf](../.github/.scala-steward.conf) configures.
A later run updates an open pull request instead of opening another.

### SCALA_STEWARD_TOKEN

Scala Steward opens the pull requests with this fine-grained personal access token.
`GITHUB_TOKEN` cannot: the organization does not allow it to open pull requests,
and CI would not start on pull requests that it opens.

1. Let fine-grained tokens of `ukiba` have no expiration
    1. In the organization's Settings:
       Personal access tokens → Settings → Fine-grained tokens:
       Set maximum lifetimes for personal access tokens:
        1. Turn `Fine-grained personal access tokens must expire` off
            1. It is 366 days by default.

1. Generate a fine-grained token at https://github.com/settings/personal-access-tokens/new
    1. Token name: `Scala Steward for ko_pulumi`
    1. Resource owner: `ukiba`
    1. Expiration: `No expiration`
    1. Repository access: Only select repositories, `ukiba/ko_pulumi`
    1. Permissions
        1. Contents: `Read and write`
        1. Metadata (Required) is automatically added.
        1. Pull requests: `Read and write`

1. Add it as the repository secret `SCALA_STEWARD_TOKEN`:
   https://github.com/ukiba/ko_pulumi/settings/secrets/actions/new

## Dependabot

[dependabot.yml](../.github/dependabot.yml) makes Dependabot check the images on Mondays.
It opens a pull request for each image, which changes the tag in the image's `FROM` line.
You set up no token for Dependabot or for CI on its pull requests.
GitHub gives those CI runs a read-only `GITHUB_TOKEN` and no Actions secrets,
and [ci.yml](../.github/workflows/ci.yml) asks only for `contents: read` and uses no secrets.
