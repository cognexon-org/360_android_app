# Android 3.4

Not compiled: the Android build tools were not reachable where these changes were made. Kotlin syntax was checked over all sources. `.github/workflows/build-apk.yml` builds and tests it on GitHub for free; the README says how.

- **Mirrored field plan fixed.** The sketch editor drew one axis upside down, so a door sketched on the left was built on the right. Sketches made with earlier versions can be put right once with Mirror in the Studio.
- **Uploads survive a busy server.** A background upload now tries again when the server is overloaded or restarting. Before, it gave up on the first error and the capture stayed on the phone.
- **Release builds use https only.** The sign-in token and photographs of private homes travel over this connection. Debug builds still allow http for a server on the office network.
- **Set the server when building:** `./gradlew assembleRelease -PbackendUrl=https://api.example.com/`
- An address typed without `http` is taken as https, unless it is a local network address.
- Links that carry upload permission no longer appear in the log of release builds, and app data is left out of cloud backup.
- **Test builds share one signing key**, so a newer one installs over the older one.
