# Android 3.4.1

- **The app builds.** `DesignModelBuilder` had a type error from before 3.4 that stopped every build.
- **Homes with an open passage can be sent.** The server refused the whole design, because the app called it `OPEN_PASSAGE` and the server and the Studio call it `OPENING`.

Checked without a phone: all sources compile with Kotlin 2.1.20 against the Android 36 system library and definitions of the other libraries, the 14 unit tests pass, and the app's own sign-in, room, scan, upload, stitching, background upload and publishing code ran against backend 4.0.3. Not checked: the finished APK, the camera and ARCore. `.github/workflows/build-apk.yml` builds the APK on GitHub; the README says how.

# Android 3.4

- **Mirrored field plan fixed.** The sketch editor drew one axis upside down, so a door sketched on the left was built on the right. Sketches made with earlier versions can be put right once with Mirror in the Studio.
- **Uploads survive a busy server.** A background upload now tries again when the server is overloaded or restarting. Before, it gave up on the first error and the capture stayed on the phone.
- **Release builds use https only.** The sign-in token and photographs of private homes travel over this connection. Debug builds still allow http for a server on the office network.
- **Set the server when building:** `./gradlew assembleRelease -PbackendUrl=https://api.example.com/`
- An address typed without `http` is taken as https, unless it is a local network address.
- Links that carry upload permission no longer appear in the log of release builds, and app data is left out of cloud backup.
- **Test builds share one signing key**, so a newer one installs over the older one.
