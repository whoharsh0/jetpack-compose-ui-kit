# Maven Central publishing

ComposeCraft CI smoke-tests `publishToMavenLocal` on version tags (`v*`).

## Prerequisites

1. [Sonatype Central Portal](https://central.sonatype.com/) account
2. GPG key for signing
3. GitHub secrets (for CI):
   - `OSSRH_USERNAME`
   - `OSSRH_PASSWORD`
   - `SIGNING_KEY`
   - `SIGNING_PASSWORD`

## Local signing (gradle.properties)

```properties
signing.keyId=YOUR_KEY_ID
signing.password=YOUR_KEY_PASSWORD
signing.secretKeyRingFile=/path/to/secring.gpg
mavenCentralUsername=...
mavenCentralPassword=...
```

## Publish command

```bash
./gradlew :composecraft:publishReleasePublicationToMavenCentralRepository
./gradlew :composecraft-core:publishReleasePublicationToMavenCentralRepository
./gradlew :composecraft-theme:publishReleasePublicationToMavenCentralRepository
```

## Group coordinates

- Group: `com.composecraft`
- Artifacts: `composecraft`, `composecraft-core`, `composecraft-theme`
