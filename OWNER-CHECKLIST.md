# Owner checklist: Maven Central for earth.exponential:exponentialcms-client

The release workflow (`.github/workflows/release.yml`) already publishes every tag `v<version>` to GitHub Releases
(jars attached) and GitHub Packages, with the workflow's own token. For Maven Central the state is (2026-12-16):

| Step | State |
|---|---|
| 1. Central Portal account and user token | done by the owner; the token is in the repository secrets |
| 2. Namespace `earth.exponential` verified | **open**: needs the DNS TXT record below, with the owner's approval |
| 3. Signing key | done: a dedicated key, in the repository secrets |
| 4. Repository secrets | done: `MAVEN_CENTRAL_USERNAME`, `MAVEN_CENTRAL_PASSWORD`, `SIGNING_KEY`, `SIGNING_KEY_PASSWORD` |
| 5. Variable `MAVEN_CENTRAL_NAMESPACE_VERIFIED=true`, then publish the released versions | **open**, after step 2 |

Until the variable is set, the Maven Central job of a release says "skipped" and does nothing else.

## 1. Central Portal account (done)

The account exists; its user token "Exponential" is kept root-only on cluster
(`/root/.config/maven-central/exponential-user-token.properties`) and is in the repository secrets. The Publisher API
does not list an account's namespaces: the portal page **Namespaces** shows them.

## 2. Verify the namespace earth.exponential (DNS TXT on exponential.earth)

The coordinates are `earth.exponential:exponentialcms-client`: the namespace is the reverse DNS name of
exponential.earth, so it is proven with a TXT record on that domain.

1. Central Portal, **Namespaces**, **Add Namespace**: `earth.exponential`.
2. The portal shows a verification key (a random string). Add it as a TXT record on the **apex** of
   `exponential.earth`, value exactly that key.
3. The DNS change is the owner's to approve, as every DNS change: it goes through `xcf` on cloud, shown first with
   `--dry-run` in a numbered list, run without it only after approval. For example
   (the zone id from `xcf zones list`):

   ```sh
   xcf dns records create --zone-id <exponential.earth zone id> --type TXT --name exponential.earth \
     --content "<verification key>" --ttl 300 --dry-run
   ```

   The record stays DNS-only (TXT records are never proxied).
4. Back in the portal, **Verify Namespace**. Once it shows "Verified" the TXT record can be removed again (also
   through `xcf`, with approval), or kept.

The alternative without DNS is `io.github.se7enxweb` (verified with a temporary public repository on GitHub named
after the verification key, or at once when the portal account signed in with the se7enxweb GitHub account). It
would change the coordinates to `io.github.se7enxweb:exponentialcms-client` in `client/build.gradle.kts`, before the
first Central release; coordinates on Maven Central are permanent. `earth.exponential` is recommended: it names the
product, not a hosting account.

## 3. Signing key (done)

A dedicated ed25519 key "Exponential CMS release signing <info@se7enx.com>", valid 5 years, passphrase protected:

- fingerprint `450D25211CF4582B074298EA1D8B0535E057EE06`
- published on keys.openpgp.org and keyserver.ubuntu.com
- private key, passphrase, public key and revocation certificate root-only on cluster under
  `/root/.config/maven-central/` (`signing-key-*`, `gnupg/`)

keys.openpgp.org shows the key without its user id until the address confirms it (a mail to info@se7enx.com, sent
when someone requests verification on <https://keys.openpgp.org/manage>); Maven Central checks by fingerprint and
also reads keyserver.ubuntu.com, so this is optional.

## 4. Repository secrets (done)

GitHub, se7enxweb/exponentialcms-client-kotlin, **Settings**, **Secrets and variables**, **Actions**:

| Secret | Value |
|---|---|
| `MAVEN_CENTRAL_USERNAME` | the user token's name: Central Portal, **Account**, **Generate User Token** |
| `MAVEN_CENTRAL_PASSWORD` | the user token's password (same page) |
| `SIGNING_KEY` | the ASCII-armored private key of step 3 |
| `SIGNING_KEY_PASSWORD` | its passphrase |

## 5. Publish the versions released before

After the namespace shows "Verified": GitHub, the repository's **Settings**, **Secrets and variables**, **Actions**,
**Variables**, add `MAVEN_CENTRAL_NAMESPACE_VERIFIED` = `true`. Then Actions, **Release**, **Run workflow**, tag `v0.0.1` (and every later tag released before the secrets existed). The
GitHub job sees the release and the package exist and leaves them unchanged; the Maven Central job uploads, signs and
releases the version through the Central Portal (`publishAndReleaseToMavenCentral`). It never uploads a version that
is on Maven Central already. A version shows on <https://central.sonatype.com/artifact/earth.exponential/exponentialcms-client>
after the portal's validation, and in `repo1.maven.org` some minutes later.

## Not needed

- GitHub Packages: the workflow's `GITHUB_TOKEN` (`packages: write`) is enough.
- The Android sample is not published anywhere.
