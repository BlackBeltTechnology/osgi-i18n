# OSGi I18N - Project Documentation

## Project Overview


**Repository:** BlackBeltTechnology/osgi-i18n
**License:** Apache License 2.0
**Java Version:** 1.8 (source compatibility), 21 (build/runtime)
**Build System:** Maven with Maven Wrapper (`./mvnw`)

1. Provides internationalization (i18n) services for OSGi-based Java applications
2. Creates JDK dynamic proxies from user-defined interfaces, where each method call resolves to a localized message from `.properties` files
3. Supports enum message translation via a dedicated `EnumI18nService`
4. Uses Guava `LoadingCache` to lazily cache locale-specific message resolvers for performance
5. Integrates with OSGi Declarative Services for automatic service registration, configuration via Config Admin, and optional `LocaleProvider` injection

## Code Instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

## Directory Structure

```
osgi-i18n/
├── i18n-api/                  # API module — interfaces, annotations, SPI contracts
├── i18n-resourcebundle/       # Implementation module — properties-based resolution with caching
├── .github/workflows/         # GitHub Actions CI/CD pipelines
├── pom.xml                    # Parent POM (groupId: hu.blackbelt.osgi.i18n)
├── mvnw / mvnw.cmd            # Maven Wrapper scripts
└── logback-test.xml           # Shared test logging configuration
```

## Core Modules

| Module | Artifact ID | Type | Purpose |
|--------|-------------|------|---------|
| `i18n-api/` | `i18n-api` | OSGi bundle | Public API: `I18nService`, `EnumI18nService` interfaces; `MessageResolver`, `MessageStreamLoader`, `LocaleProvider` SPI; `@Message`, `@MessageByKey`, `@MessageByEnum` annotations; `I18NUtil` for BCP47 locale parsing |
| `i18n-resourcebundle/` | `i18n-impl` | OSGi bundle | Implementation: `I18nServiceImpl` and `EnumI18nServiceImpl` OSGi components; Guava-cached locale resolvers; `.properties` file loading with locale fallback chain; `SimpleParameterTemplater` for `{0}` placeholder substitution |

## Technology Stack

### Core Technologies
- **Java 1.8** — source/target compatibility level
- **OSGi R6** (6.0.0) — core framework, Declarative Services 1.3, Metatype annotations
- **Google Guava** (30.0-jre) — `LoadingCache` for lazy locale-based resolver caching (max 500 entries)
- **Lombok** (1.18.48) — `@Slf4j` logging, boilerplate reduction; excluded from bundle imports via `!lombok`

### Build & Quality
- **Maven** with Wrapper (targets Java 21 runtime)
- **maven-bundle-plugin** (5.1.2) — OSGi bundle packaging
- **JUnit 4** (4.12) + **JUnit Jupiter** (5.6.2) — unit testing
- **Mockito** (5.25.0) — mocking framework
- **hu.blackbelt.osgi.utils:osgi-test** (1.0.10) — `MockOsgi` utility for setting `@Reference` fields in tests
- **JaCoCo** (0.8.16) — code coverage reporting
- **Checkstyle** (8.10), **PMD** (6.3.0), **FindBugs** (3.0.1) — static analysis (configured in parent POM)
- **SonarQube** — quality metrics integration

## Build Commands

```bash
# Full build (compile, test, package, install)
./mvnw clean install

# Run all tests
./mvnw clean test

# Run a specific test class
./mvnw test -pl i18n-resourcebundle -Dtest=I18nServiceImplTest

# Run a specific test method
./mvnw test -pl i18n-resourcebundle -Dtest=I18nServiceImplTest#testChangeLanguage

# Generate coverage report
./mvnw clean test jacoco:report
# Report at: i18n-resourcebundle/target/site/jacoco/index.html
```

### Maven Profiles

| Profile | Purpose |
|---------|---------|
| `modules` | Activates `i18n-api` and `i18n-resourcebundle` submodules (active by default unless `skipModules=true`) |
| `sign-artifacts` | Signs artifacts using `sign-maven-plugin` for release |
| `release-judong` | Deploys to JUDO Nexus (`nexus.judo.technology`) |
| `release-central` | Deploys to Maven Central via Sonatype OSSRH |
| `generate-github-asciidoc-diagrams` | Generates PNG diagrams from AsciiDoc files using AsciidoctorJ |
| `update-source-code-license` | Updates Apache 2.0 license headers in source files |

## Key Configuration Files

| File | Purpose |
|------|---------|
| `pom.xml` | Parent POM: shared dependencies, plugin config, profiles, version (`${revision}` = 1.1.0-SNAPSHOT) |
| `i18n-api/pom.xml` | API module POM, depends only on `osgi.core` |
| `i18n-resourcebundle/pom.xml` | Impl module POM, depends on `i18n-api`, Guava, OSGi DS/Metatype |
| `logback-test.xml` | Shared Logback config for test execution (referenced via `maven.multiModuleProjectDirectory`) |
| `.github/workflows/build.yml` | Main CI pipeline: build, deploy, tag, release |
| `.github/workflows/release.yml` | Manual release trigger: creates PRs for master and develop |

## Development Environment

**Required:**
- Java 21 JDK (source compiles to Java 8 bytecode)
- Maven 3.6+ (or use the included `./mvnw` wrapper)
- Git

**IDE Setup:**
- Enable Lombok annotation processing
- Import as Maven project
- Source level: Java 1.8

## Git Workflow

- **Main Branch:** `develop`
- **Release Branch:** `master`
- **Versioning:** `${revision}` property in parent POM (currently 1.1.0-SNAPSHOT), CI-friendly with `flatten-maven-plugin`
- **Branch Naming:** `feature/JNG-NUMBER_summary`, `bugfix/JNG-NUMBER_summary`, `hotfix/JNG-NUMBER_summary`
- **Commit Rule:** Every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI:** GitHub Actions on self-hosted `judong` runner, 30-minute timeout, JDK 21 Zulu

## Important Notes

1. All OSGi bundles exclude Lombok from Import-Package (`!lombok`) — this is required in every module's `maven-bundle-plugin` configuration
2. The `I18nServiceImpl` registers proxies as OSGi services in the `BundleContext` — always call `unregister()` during cleanup to avoid service leaks
3. Properties files must be on the classpath at the path matching the interface's fully qualified name (dots → slashes), e.g. `hu/blackbelt/osgi/i18n/messages/FooMessages.properties`
4. Locale fallback in `LocalePropertiesFileLoader` tries variant → country → language → default (most specific first)
5. The Guava `LoadingCache` has a fixed max size of 500 locale entries — each unique locale creates a new `ClassBasedPropertiesFileMessageResolver`
6. `SimpleParameterTemplater` uses `{0}`, `{1}`, ... placeholders with regex-based replacement — not `java.text.MessageFormat`
7. Tests use `MockOsgi.setReference()` to inject OSGi `@Reference` fields without a running OSGi container
8. The `@Message` annotation supports both inline templates (`value`) and property key overrides (`key`) — if `key` is set, it takes precedence

## Related Documentation

- [README.md](README.md) — Project overview with architecture diagrams
- [CONTRIBUTING.md](CONTRIBUTING.md) — Contribution guidelines and development workflow
- [.github/CIFLOW.md](.github/CIFLOW.md) — Detailed CI/CD pipeline documentation with flow diagrams

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.

<!-- dox-check -->
## Pull request check for `AGENTS.md` rows

Which files need a row: files in a directory that has an `AGENTS.md`. Files in the repository root need none, and files
in an existing directory without an `AGENTS.md` need none until it gets one; never add them to this file. A new source
directory gets its own `AGENTS.md`. Without the `kb_*` tools, search with `rg` and read the files directly.

`.github/workflows/dox.yml` reports on a pull request: a changed file whose row was not updated, a deleted file that still
has a row, and in `src/` also a new file without a row, a new directory without an `AGENTS.md`, and a new row that
names a missing file. It does not ask for changes to `pom.xml` rows. With `--mode warn` in the workflow it only reports, with `--mode fail` it fails the pull request.
Run it before you push: `python3 .github/scripts/check-dox.py --base origin/develop` (`origin/master` in a repository
without `develop`).

Rows still right after the change? End a commit message with an empty line and then this line:
`Dox-Unchanged: <reason>`
It counts for every unchanged row of the pull request, so read them all first.
