# Owner checklist: Maven Central for earth.exponential:exponentialcms-client

The release workflow (`.github/workflows/release.yml`) already publishes every tag `v<version>` to GitHub Releases
(jars attached) and GitHub Packages, with the workflow's own token. Maven Central needs an account, a verified
namespace and a signing key that only the owner can create. Until the four secrets below exist, the Maven Central job
of a release says "skipped" and does nothing else.

Nothing here was created on anyone's behalf: no account, no key, no DNS record.

## 1. Central Portal account

1. Sign in at <https://central.sonatype.com> (GitHub or Google sign-in, or a new account) with the 7x organization
   identity, and turn on two-factor authentication.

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

## 3. Signing key

Maven Central accepts only signed artifacts.

1. On a trusted machine (not a shared server), create a key for releases:
   `gpg --quick-gen-key "Exponential releases <info@se7enx.com>" ed25519 sign 3y`
2. Publish the public key, so Central can check the signatures:
   `gpg --keyserver keyserver.ubuntu.com --send-keys <key id>` (also `keys.openpgp.org`).
3. Export the private key, ASCII-armored, for the secret: `gpg --armor --export-secret-keys <key id>`.

## 4. Repository secrets

GitHub, se7enxweb/exponentialcms-client-kotlin, **Settings**, **Secrets and variables**, **Actions**:

| Secret | Value |
|---|---|
| `MAVEN_CENTRAL_USERNAME` | the user token's name: Central Portal, **Account**, **Generate User Token** |
| `MAVEN_CENTRAL_PASSWORD` | the user token's password (same page) |
| `SIGNING_KEY` | the ASCII-armored private key of step 3 |
| `SIGNING_KEY_PASSWORD` | its passphrase |

## 5. Publish the versions released before

Actions, **Release**, **Run workflow**, tag `v0.0.1` (and every later tag released before the secrets existed). The
GitHub job sees the release and the package exist and leaves them unchanged; the Maven Central job uploads, signs and
releases the version through the Central Portal (`publishAndReleaseToMavenCentral`). It never uploads a version that
is on Maven Central already. A version shows on <https://central.sonatype.com/artifact/earth.exponential/exponentialcms-client>
after the portal's validation, and in `repo1.maven.org` some minutes later.

## Not needed

- GitHub Packages: the workflow's `GITHUB_TOKEN` (`packages: write`) is enough.
- The Android sample is not published anywhere.
