<!--
SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
SPDX-License-Identifier: MIT
-->
# GitHub Workflows

A collection of reusable GitHub workflows.

## Introduction

We often need GitHub workflows to perform Continuous Integration (CI) of our
software. This repository provides a set of reusable workflow templates to
assist with this task.

## Usage

Call the desired template from a workflow in the `.github/workflows` directory
of your repository, passing its inputs in `with` and its secrets in `secrets`:

```yaml
name: yaml-lint
'on':
  push:
    branches:
      - main
  pull_request:
permissions: {}
jobs:
  yaml-lint:
    permissions:
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/yaml-lint-template.yml@main
    with:
      workdir: "config"
```

All inputs are optional. Secrets are required unless stated otherwise. Every
job has a timeout of 30 minutes. The `*-test.yml` files in `.github/workflows`
are working examples of how to call each template.

### Permissions

Every job of a template declares only the permissions it needs. Since a called
workflow cannot use more permissions than the calling workflow grants, the
calling job must grant at least `contents: read`, plus the permissions listed
in the template section, if any. Grant them in the calling job, as in the
example above, rather than in the whole workflow.

### Secrets

Templates receive secrets only through `secrets`, never by inheritance. Values
such as tokens and passwords must be created as repository secrets in
**Settings → Secrets and variables → Actions → New repository secret** and then
passed to the template, as in `sr_token: ${{ secrets.SONAR_TOKEN }}`. The
secret names suggested below are the ones used by the `*-test.yml` files. The
`GITHUB_TOKEN` secret is created by GitHub for every workflow run and must not
be created by hand.

### Duplication

The duplication templates use [Simian](https://simian.quandarypeak.com/) and
fail when 16 or more significant lines are repeated. In Java, JavaScript,
Python and C/C++ files, lines between `//simian-off` and `//simian-on` comments
(`#simian-off` and `#simian-on` in Python) are ignored. The markers must not
have a space after the comment delimiter, otherwise Simian does not recognize
them. Since Ruff formats `#simian-off` as `# simian-off`, keep the Python
markers inside a `# fmt: off` and `# fmt: on` region. Simian does not support
these markers in CSS, SCSS, Sass, HTML, TypeScript or XML files.

### Releases

The release templates accept a `publishing` input (default: `true`). When it is
`true`, they publish the release to the Central Portal, GitHub Packages, GitHub
releases or PyPI. When it is `false`, they only test the release: they run
every step, including the build, the signing and the checks of what would be
published, but skip the publication itself. This allows testing a release on
every push, pull request or tag without publishing anything, as the
`*-release-test.yml` files of this repository do.

```yaml
name: latex-release-test
'on':
  push:
    branches:
      - main
  pull_request:
permissions: {}
jobs:
  latex-release-test:
    permissions:
      contents: write
    uses: fabriciofx/github-workflows/.github/workflows/latex-release-template.yml@main
    with:
      workdir: "paper"
      publishing: false
    secrets:
      gh_token: ${{ secrets.GITHUB_TOKEN }}
```

### Linters

The templates based on [reviewdog](https://github.com/reviewdog) (actionlint,
misspell, typos, shfmt, ShellCheck, yamllint and Trivy) check all files, not
only the changed lines, and fail on any finding, including the informational
ones.

## Workflows

The templates are grouped by language or purpose:

- **General**: `action-lint-template.yml`, `action-security-template.yml`,
  `any-sonar-template.yml`, `check-semver-tag-template.yml`,
  `markdown-lint-template.yml`, `spell-lint-template.yml`,
  `trivy-security-template.yml`, `yaml-lint-template.yml`.
- **License**: `license-copyright-template.yml`, `license-reuse-template.yml`.
- **Bash**: `bash-lint-template.yml`, `bash-format-template.yml`.
- **C/C++**: `c-cpp-build-template.yml`, `c-cpp-windows-build-template.yml`,
  `c-cpp-release-template.yml`, `c-cpp-duplication-template.yml`.
- **F#**: `fsharp-build-template.yml`.
- **Java**: `java-build-template.yml`, `java-build-with-docker-template.yml`,
  `java-coverage-template.yml`, `java-codecov-template.yml`,
  `java-dependency-security-template.yml`, `java-duplication-template.yml`,
  `java-infer-template.yml`, `java-sonar-template.yml`,
  `java-central-release-template.yml`, `java-github-release-template.yml`.
- **LaTeX**: `latex-build-template.yml`, `latex-lint-template.yml`,
  `latex-release-template.yml`.
- **Python**: `python-lint-template.yml`, `python-format-template.yml`,
  `python-tests-template.yml`, `python-release-template.yml`,
  `python-duplication-template.yml`.
- **Web**: `css-duplication-template.yml`, `scss-duplication-template.yml`,
  `html-duplication-template.yml`, `js-duplication-template.yml`,
  `ts-duplication-template.yml`.
- **XML**: `xml-lint-template.yml`, `xml-duplication-template.yml`.

## General

### Action Lint

`action-lint-template.yml` checks GitHub workflow files for issues using
[actionlint](https://github.com/rhysd/actionlint) through
[action-actionlint](https://github.com/reviewdog/action-actionlint).

This template has no inputs or secrets.

### Action Security

`action-security-template.yml` checks GitHub workflow files for security
issues using [zizmor](https://github.com/zizmorcore/zizmor) and uploads the
results to GitHub code scanning. Rules can be configured in a
`.github/zizmor.yml` file, as in this repository. On private repositories,
code scanning requires GitHub Code Security to be enabled.

Permissions: `actions: read`, `contents: read` and `security-events: write`.

Inputs:

- `workdir` (default: `.github/workflows/`): Directory or file to be checked.

Secrets:

- `gh_token`: GitHub token used by zizmor to query the GitHub API. Use
  `secrets.GITHUB_TOKEN`.

```yaml
jobs:
  action-security:
    permissions:
      actions: read
      contents: read
      security-events: write
    uses: fabriciofx/github-workflows/.github/workflows/action-security-template.yml@main
    secrets:
      gh_token: ${{ secrets.GITHUB_TOKEN }}
```

### Any Sonar

`any-sonar-template.yml` analyzes the source code of any language using
[SonarQube Cloud](https://www.sonarsource.com/products/sonarcloud/). It creates
a `sonar-project.properties` file in the working directory and runs the
[SonarQube scan action](https://github.com/SonarSource/sonarqube-scan-action).

To configure it, import the repository into SonarQube Cloud, disable
**Automatic Analysis** in the project settings (**Administration → Analysis
Method**), and generate a token in **My Account → Security**.

Inputs:

- `workdir` (default: `.`): Directory where the analysis runs.
- `sonar_host_url` (default: `https://sonarcloud.io`): URL of the Sonar
  server.

Secrets:

- `sr_token`: Sonar authentication token. Suggested secret: `SONAR_TOKEN`.
- `sr_organization`: Sonar organization key. Suggested secret:
  `SONAR_ORGANIZATION`.
- `sr_project_key`: Sonar project key. Suggested secret: `SONAR_PROJECT_KEY`.

```yaml
jobs:
  any-sonar:
    permissions:
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/any-sonar-template.yml@main
    secrets:
      sr_token: ${{ secrets.SONAR_TOKEN }}
      sr_organization: ${{ secrets.SONAR_ORGANIZATION }}
      sr_project_key: ${{ secrets.SONAR_PROJECT_KEY }}
```

### Check Semver Tag

`check-semver-tag-template.yml` checks whether the pushed tag follows the
`MAJOR.MINOR.PATCH` format of [Semantic Versioning](https://semver.org/) and
cancels the workflow run if it does not. Use it in workflows triggered by tags.

Permissions: `actions: write`, to cancel the workflow run.

This template has no inputs or secrets.

```yaml
'on':
  push:
    tags:
      - '*'
jobs:
  check-semver-tag:
    permissions:
      actions: write
    uses: fabriciofx/github-workflows/.github/workflows/check-semver-tag-template.yml@main
```

### Markdown Lint

`markdown-lint-template.yml` checks Markdown files (`*.md`) using
[markdownlint-cli2](https://github.com/DavidAnson/markdownlint-cli2) through
[markdownlint-cli2-action](https://github.com/DavidAnson/markdownlint-cli2-action).
Rules can be configured in a `.markdownlint-cli2.yaml` or `.markdownlint.yaml`
file.

Inputs:

- `workdir` (default: `.`): Directory whose Markdown files are checked.

### Spell Lint

`spell-lint-template.yml` checks the spelling of the source code using
[typos](https://github.com/crate-ci/typos) and
[misspell](https://github.com/golangci/misspell), through
[action-typos](https://github.com/reviewdog/action-typos) and
[action-misspell](https://github.com/reviewdog/action-misspell). typos can be
configured in a `.typos.toml` file. Words listed one per line in a `.misspell`
file in the working directory are ignored by misspell.

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### Trivy Security

`trivy-security-template.yml` scans the files for known vulnerabilities,
including development dependencies, using
[Trivy](https://github.com/aquasecurity/trivy) through
[action-trivy](https://github.com/reviewdog/action-trivy). Vulnerabilities
without a fix are ignored.

Inputs:

- `workdir` (default: `.`): Directory to be scanned.

### YAML Lint

`yaml-lint-template.yml` checks YAML files (`*.yml`, `*.yaml`) using
[yamllint](https://github.com/adrienverge/yamllint) through
[action-yamllint](https://github.com/reviewdog/action-yamllint). Rules can be
configured in a `.yamllint` file.

Inputs:

- `workdir` (default: `.`): Directory whose YAML files are checked.

## License

### License Copyright

`license-copyright-template.yml` checks that source files contain a copyright
header line (e.g., "Copyright (C) 2025-2026 Fabrício Barros Cabral") matching
the one in the `LICENSE.txt` file, using
[copyrights-action](https://github.com/yegor256/copyrights-action). The checked
files are `*.asm`, `*.bib`, `*.cls`, `*.cpp`, `*.css`, `*.dtx`, `*.g4`,
`*.groovy`, `*.h`, `*.html`, `*.ini`, `*.ins`, `*.java`, `*.js`, `*.lua`,
`*.php`, `*.pl`, `*.properties`, `*.py`, `*.rb`, `*.rs`, `*.scss`, `*.sh`,
`*.tex`, `*.toml`, `*.ts`, `*.xhtml`, `*.xml`, `*.xsd`, `*.xsl`, `*.yaml`,
`*.yml`, `Dockerfile`, `Makefile` and `Rakefile`.

This template has no inputs or secrets.

### License REUSE

`license-reuse-template.yml` checks copyright and license compliance using
[REUSE](https://reuse.software) through
[reuse-action](https://github.com/fsfe/reuse-action). Every file must have
copyright and license information, either in its header or in a `REUSE.toml`
file, and the license texts must be in the `LICENSES` directory.

This template has no inputs or secrets.

## Bash

### Bash Lint

`bash-lint-template.yml` checks Bash scripts (`*.sh`, `*.bash` and files with
a shebang) for bugs, bad practices and portability problems using
[ShellCheck](https://www.shellcheck.net/) through
[action-shellcheck](https://github.com/reviewdog/action-shellcheck).

Inputs:

- `workdir` (default: `.`): Directory whose scripts are checked.

### Bash Format

`bash-format-template.yml` checks the code style of Bash scripts using
[bashate](https://github.com/openstack/bashate) and
[shfmt](https://github.com/mvdan/sh) through
[action-shfmt](https://github.com/reviewdog/action-shfmt). shfmt runs with the
`-ci -sr -i 2 -bn` flags, and the check fails if it reformats any script.

Inputs:

- `workdir` (default: `.`): Directory whose scripts are checked.

## C/C++

The C/C++ build and release templates expect an Autotools project. The
working directory must contain an executable `autogen.sh` or `configure`, or a
`Makefile`, and a `configure.ac` from which the package name and version are
read. The `Makefile` must provide the `dist` target, which creates
`<name>-<version>.tar.gz`, and the `binary-dist` target, which creates
`<name>-<version>-bin.tar.gz`. System dependencies can be listed, one per line,
in `apt-packages.txt` (Linux) and `brew-packages.txt` (macOS).

### C/C++ Build

`c-cpp-build-template.yml` builds the project on Linux and macOS and uploads
the source and binary packages as the `linux-dist` and `macos-dist` artifacts.

Inputs:

- `workdir` (default: `.`): Directory where the project is built.

### C/C++ Windows Build

`c-cpp-windows-build-template.yml` builds the project on Windows using
[MSYS2](https://www.msys2.org/) with MinGW64 and uploads the binary package as
the `windows-dist` artifact.

Inputs:

- `workdir` (default: `.`): Directory where the project is built.

### C/C++ Release

`c-cpp-release-template.yml` builds the project with the C/C++ Build template
and creates a GitHub release named after the pushed tag, with the source and
binary packages for Linux and macOS and automatically generated release notes.
The release must not exist yet.

Permissions: `contents: write`.

Inputs:

- `workdir` (default: `.`): Directory where the project is built.
- `publishing` (default: `true`): Create the release. When `false`, list the
  packages instead.

Secrets:

- `gh_token`: GitHub token used to create the release. Use
  `secrets.GITHUB_TOKEN`.

```yaml
'on':
  push:
    tags:
      - '[0-9]+.[0-9]+.[0-9]+'
jobs:
  c-cpp-release:
    permissions:
      contents: write
    uses: fabriciofx/github-workflows/.github/workflows/c-cpp-release-template.yml@main
    secrets:
      gh_token: ${{ secrets.GITHUB_TOKEN }}
```

### C/C++ Duplication

`c-cpp-duplication-template.yml` checks C/C++ code (`*.c`, `*.cpp`) for
duplication using [Simian](https://simian.quandarypeak.com/), honoring the
`//simian-off` and `//simian-on` markers.

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

## F\#

### F# Build

`fsharp-build-template.yml` restores and builds an F# project on Linux, macOS
and Windows, with .NET 6, 7, 8 and 9 available. This configuration is inspired
by [Giraffe](https://github.com/giraffe-fsharp/Giraffe/blob/master/.github/workflows/build-and-test.yml).

Inputs:

- `workdir` (default: `.`): Directory where the project is built.

## Java

The Java templates use [Maven](https://maven.apache.org/), or the Maven Wrapper
`mvnw` when present, with Java Temurin 25. Some of them require specific Maven
profiles in the `pom.xml`, as described below. The build templates cache the
Maven repository; the release templates do not, so that a poisoned cache cannot
reach the published artifacts.

### Java Build

`java-build-template.yml` builds a Java project on Linux, macOS and Windows,
keeping LF line endings on Windows.
If the `qulice` profile exists, it is enabled; the profile must bind the
`check` goal of the
[qulice-maven-plugin](https://github.com/yegor256/qulice) to an execution,
otherwise qulice does not run.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

### Java Build With Docker

`java-build-with-docker-template.yml` builds a Java project on Linux, where
Docker is available (e.g., for tests using
[Testcontainers](https://testcontainers.com/)). If the `qulice` profile exists,
it is enabled.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

### Java Coverage

`java-coverage-template.yml` builds a Java project with the `jacoco` profile,
which must check the code coverage.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

### Java Codecov

`java-codecov-template.yml` runs the tests with the `jacoco` profile and
uploads the coverage report to [Codecov](https://codecov.io). The upload token
is found in the repository settings on Codecov.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

Secrets:

- `codecov_token`: Codecov upload token. Suggested secret: `CODECOV_TOKEN`.

```yaml
jobs:
  java-codecov:
    permissions:
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/java-codecov-template.yml@main
    secrets:
      codecov_token: ${{ secrets.CODECOV_TOKEN }}
```

### Java Dependency Security

`java-dependency-security-template.yml` builds a Java project and scans it for
known vulnerabilities, including development dependencies, using
[Trivy](https://github.com/aquasecurity/trivy) through
[action-trivy](https://github.com/reviewdog/action-trivy). Vulnerabilities
without a fix are ignored. If the `qulice` profile exists, it is enabled.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

### Java Duplication

`java-duplication-template.yml` checks Java code (`*.java`) for duplication
using [Simian](https://simian.quandarypeak.com/). Directories named `it` and
lines between the `//simian-off` and `//simian-on` markers are ignored.

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### Java Infer

`java-infer-template.yml` analyzes Java code using
[Infer](https://fbinfer.com/) and fails if any issue is found.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.

### Java Sonar

`java-sonar-template.yml` builds a Java project and analyzes it using
[SonarQube Cloud](https://www.sonarsource.com/products/sonarcloud/) with the
`sonar` profile, which must exist in the `pom.xml`. Configure SonarQube Cloud
as described in the Any Sonar template.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.
- `sonar_host_url` (default: `https://sonarcloud.io`): URL of the Sonar
  server.

Secrets:

- `sr_token`: Sonar authentication token. Suggested secret: `SONAR_TOKEN`.
- `sr_organization`: Sonar organization key. Suggested secret:
  `SONAR_ORGANIZATION`.
- `sr_project_key`: Sonar project key. Suggested secret: `SONAR_PROJECT_KEY`.

```yaml
jobs:
  java-sonar:
    permissions:
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/java-sonar-template.yml@main
    secrets:
      sr_token: ${{ secrets.SONAR_TOKEN }}
      sr_organization: ${{ secrets.SONAR_ORGANIZATION }}
      sr_project_key: ${{ secrets.SONAR_PROJECT_KEY }}
```

### Java Central Release

`java-central-release-template.yml` releases a Java project to
[Maven Central](https://central.sonatype.com/) when a tag in the
`MAJOR.MINOR.PATCH` format is pushed. The tag becomes the project version.
Before releasing, it checks that no other workflow run for the latest commit of
the `main` branch has failed or is still running. The `pom.xml` must contain
the `sonatype` profile, which signs the artifacts with the
[Maven GPG Plugin](https://maven.apache.org/plugins/maven-gpg-plugin/) and
deploys them to Maven Central. The template adds to the Maven `settings.xml`
the `central` server, with the user token, and the `gpg` profile, with the
`gpg.keyname` property, so the `sonatype` profile must use `central` as the
server ID.

To configure it, verify your namespace and generate a user token in the
[Central Portal](https://central.sonatype.com/account), and create a GPG key as
described below.

Permissions: `actions: read` and `contents: read`.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.
- `publishing` (default: `true`): Publish to Maven Central. When `false`, use
  the tag as the version, or `0.0.0` when not run by a tag, skip the check of
  the other workflow runs, and build and sign the bundle without uploading it,
  failing if the artifacts were not signed.

Secrets:

- `release_keyname`: ID of the GPG key used to sign the artifacts. Suggested
  secret: `GPG_KEYNAME`.
- `release_passphrase`: Passphrase of the GPG key. Suggested secret:
  `GPG_PASSPHRASE`.
- `release_private_key`: GPG private key, in ASCII armor. Suggested secret:
  `GPG_PRIVATE_KEY`.
- `release_username`: Username of the Central Portal user token. Suggested
  secret: `CENTRAL_USERNAME`.
- `release_password`: Password of the Central Portal user token. Suggested
  secret: `CENTRAL_PASSWORD`.

```yaml
'on':
  push:
    tags:
      - '[0-9]+.[0-9]+.[0-9]+'
jobs:
  java-central-release:
    permissions:
      actions: read
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/java-central-release-template.yml@main
    secrets:
      release_keyname: ${{ secrets.GPG_KEYNAME }}
      release_passphrase: ${{ secrets.GPG_PASSPHRASE }}
      release_private_key: ${{ secrets.GPG_PRIVATE_KEY }}
      release_username: ${{ secrets.CENTRAL_USERNAME }}
      release_password: ${{ secrets.CENTRAL_PASSWORD }}
```

To create the GPG key:

- Generate a GPG key pair:

```bash
gpg --full-generate-key
```

- List your keys and copy the key ID (e.g., `0123456789ABDEF0`), to be used as
  `release_keyname`:

```bash
gpg --list-secret-keys --keyid-format LONG
```

```text
sec   rsa4096/0123456789ABDEF0 2025-05-06 [SC]
      ABCDEF0123456789ABCDEF0123456789ABCDEF01
uid                 [ultimate] Your Name <your.email@example.com>
ssb   rsa4096/FEDCBA9876543210 2025-05-06 [E]
```

- Publish your public key:

```bash
gpg --keyserver keyserver.ubuntu.com --send-keys 0123456789ABDEF0
```

- Export your private key, to be used as `release_private_key`:

```bash
gpg --armor --export-secret-keys 0123456789ABDEF0
```

### Java GitHub Release

`java-github-release-template.yml` deploys a Java project to
[GitHub Packages](https://github.com/features/packages) and creates a GitHub
release named after the pushed tag, with its JAR, sources and Javadoc, when a
tag in the `MAJOR.MINOR.PATCH` format is pushed. The tag becomes the project
version, and the release must not exist yet. Before releasing, it checks that
no other workflow run for the latest commit of the `main` branch has failed or
is still running.

The `pom.xml` must contain the `github-packages` profile, whose distribution
repository has the `github-packages` ID and the
`https://maven.pkg.github.com/<owner>/<repository>` URL. The template
authenticates to it with the `GITHUB_TOKEN` of the workflow run, so no secret
is needed. The artifacts must be named
`<repository>-<version>.jar`, `<repository>-<version>-sources.jar` and
`<repository>-<version>-javadoc.jar`, where `<repository>` is the name of the
GitHub repository.

Permissions: `actions: read`, `contents: write` and `packages: write`.

Inputs:

- `workdir` (default: `.`): Directory of the Maven project.
- `publishing` (default: `true`): Deploy to GitHub Packages and create the
  release. When `false`, use the tag as the version, or `0.0.0` when not run by
  a tag, skip the check of the other workflow runs, deploy to the local
  `target/dry-run` directory and list the JARs instead of creating the release.

```yaml
'on':
  push:
    tags:
      - '[0-9]+.[0-9]+.[0-9]+'
jobs:
  java-github-release:
    permissions:
      actions: read
      contents: write
      packages: write
    uses: fabriciofx/github-workflows/.github/workflows/java-github-release-template.yml@main
```

## LaTeX

### LaTeX Build

`latex-build-template.yml` compiles a LaTeX document by running `make` in a
[TeX Live](https://github.com/xu-cheng/latex-docker) container and uploads the
generated PDF files as the `document` artifact. The working directory must
contain a `Makefile`.

Inputs:

- `workdir` (default: `.`): Directory of the LaTeX document.

### LaTeX Lint

`latex-lint-template.yml` checks each LaTeX file (`*.tex`) using
[lacheck](https://ctan.org/pkg/lacheck) through
[texlive-action](https://github.com/xu-cheng/texlive-action), from the file's
own directory, and fails if lacheck reports any warning.

Inputs:

- `workdir` (default: `.`): Directory whose LaTeX files are checked.

### LaTeX Release

`latex-release-template.yml` compiles a LaTeX document with the LaTeX Build
template and creates a GitHub release named after the pushed tag, with the
generated PDF files and automatically generated release notes. The release must
not exist yet.

Permissions: `contents: write`.

Inputs:

- `workdir` (default: `.`): Directory of the LaTeX document.
- `publishing` (default: `true`): Create the release. When `false`, list the
  PDF files instead.

Secrets:

- `gh_token`: GitHub token used to create the release. Use
  `secrets.GITHUB_TOKEN`.

```yaml
'on':
  push:
    tags:
      - '[0-9]+.[0-9]+.[0-9]+'
jobs:
  latex-release:
    permissions:
      contents: write
    uses: fabriciofx/github-workflows/.github/workflows/latex-release-template.yml@main
    secrets:
      gh_token: ${{ secrets.GITHUB_TOKEN }}
```

## Python

### Python Lint

`python-lint-template.yml` checks Python code for errors using
[Ruff](https://docs.astral.sh/ruff/).

Inputs:

- `workdir` (default: `.`): Directory of the Python project.

### Python Format

`python-format-template.yml` checks the formatting of Python code using
[Ruff](https://docs.astral.sh/ruff/).

Inputs:

- `workdir` (default: `.`): Directory of the Python project.

### Python Tests

`python-tests-template.yml` runs the tests of a Python project with Python
3.11 to 3.15. It runs `make install` and `make test` when there is a
`Makefile`, otherwise it uses [uv](https://docs.astral.sh/uv/) when there is a
`uv.lock`, or `pip` with a `requirements.txt` and
[pytest](https://docs.pytest.org/en/stable/).

Inputs:

- `workdir` (default: `.`): Directory of the Python project.

Secrets (optional): when `ssl_server_key` is provided, the three secrets are
decoded from Base64 into the `certificates` directory, as `server.key`,
`server.crt` and `ca.crt`, for tests that need SSL. Encode each file with
`base64 -w 0 <file>` before creating the secret.

- `ssl_server_key`: Private key of the SSL server. Suggested secret:
  `SSL_SERVER_KEY`.
- `ssl_server_crt`: Certificate of the SSL server. Suggested secret:
  `SSL_SERVER_CRT`.
- `ssl_ca_crt`: Certificate of the certificate authority (CA). Suggested
  secret: `SSL_CA_CRT`.

```yaml
jobs:
  python-tests:
    permissions:
      contents: read
    uses: fabriciofx/github-workflows/.github/workflows/python-tests-template.yml@main
    secrets:
      ssl_server_key: ${{ secrets.SSL_SERVER_KEY }}
      ssl_server_crt: ${{ secrets.SSL_SERVER_CRT }}
      ssl_ca_crt: ${{ secrets.SSL_CA_CRT }}
```

### Python Release

`python-release-template.yml` builds a Python package, with `uv build` when
there is a `uv.lock` or with `python -m build` otherwise, checks it with
[twine](https://twine.readthedocs.io/) and publishes it to
[PyPI](https://pypi.org/) using
[trusted publishing](https://docs.pypi.org/trusted-publishers/), so no secret
is needed. To configure it, add a trusted publisher to your PyPI project with
your GitHub owner, your repository name and the file name of the calling
workflow (e.g., `python-release.yml`). Note that PyPI
[does not officially support](https://docs.pypi.org/trusted-publishers/troubleshooting/)
trusted publishing from reusable workflows.

Permissions: `contents: read` and `id-token: write`.

Inputs:

- `workdir` (default: `.`): Directory of the Python project.
- `publishing` (default: `true`): Publish to PyPI. When `false`, build and
  check the package without publishing it.

```yaml
'on':
  push:
    tags:
      - '[0-9]+.[0-9]+.[0-9]+'
jobs:
  python-release:
    permissions:
      contents: read
      id-token: write
    uses: fabriciofx/github-workflows/.github/workflows/python-release-template.yml@main
```

### Python Duplication

`python-duplication-template.yml` checks Python code (`*.py`) for duplication
using [Simian](https://simian.quandarypeak.com/), honoring the `#simian-off`
and `#simian-on` markers.

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

## Web

The templates below check code for duplication using
[Simian](https://simian.quandarypeak.com/). Only JavaScript honors the
`//simian-off` and `//simian-on` markers.

### CSS Duplication

`css-duplication-template.yml` checks CSS code (`*.css`).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### SCSS Duplication

`scss-duplication-template.yml` checks SCSS and Sass code (`*.scss`, `*.sass`).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### HTML Duplication

`html-duplication-template.yml` checks HTML code (`*.html`, `*.htm`).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### JavaScript Duplication

`js-duplication-template.yml` checks JavaScript code (`*.js`).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

### TypeScript Duplication

`ts-duplication-template.yml` checks TypeScript code (`*.ts`).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.

## XML

### XML Lint

`xml-lint-template.yml` checks the formatting of XML files (`*.xml`, `*.xsl`,
`*.xsd`, `*.xhtml`) using [xcop](https://github.com/yegor256/xcop) through
[xcop-action](https://github.com/g4s8/xcop-action).

This template has no inputs or secrets.

### XML Duplication

`xml-duplication-template.yml` checks XML files (`*.xml`) for duplication using
[Simian](https://simian.quandarypeak.com/).

Inputs:

- `workdir` (default: `.`): Directory whose files are checked.
