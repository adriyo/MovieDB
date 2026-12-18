This is a Kotlin Multiplatform project, currently targeting Android only, built with the [Kotlin Toolchain](https://kotlin-toolchain.org/dev/).

- [/androidApp](./androidApp) contains the Android application.
- [/build-config](./build-config) contains the build configuration used to generate AppEnvironment from variables in `local.properties`
- [/iosApp](./iosApp) contains the iOS application.
- [/shared](./shared) holds the code shared across your applications — Compose UI, business logic, and platform-specific implementations. [src](./shared/src) is for common code; the sibling `src@<platform>` folders (for example `src@android`) hold code compiled only for the platform named in the folder.

The `kotlin` (macOS/Linux) and `kotlin.bat` (Windows) scripts in the project root are self-bootstrapping wrappers for the Kotlin Toolchain: they download the pinned toolchain version on first use, so no separate installation is required. Build the whole project with `./kotlin build`.

### Running

Before running the project, you need to create `local.properties` file within [/build-config](./build-config)

I also provide a template file there and you can simply remove the .template suffix

Use the run configurations provided by the run widget in your IDE's toolbar. You can also run each module from the command line:

- Android app: `./kotlin run -m androidApp`
- ~iOS app: `./kotlin run -m iosApp`~

To run on specific device, check the connected device with `adb devices`, get your device ID, and append `-d YOUR_DEVICE_ID`:
```bash
./kotlin run -m androidApp -d YOUR_DEVICE_ID
```

### Testing

Run the project's tests with `./kotlin test`, or `./kotlin test -m <module>` for a single module.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html), [Kotlin Toolchain](https://kotlin-toolchain.org/dev/), [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/).

### Media

The `/media` folder contains the UI result of the project.

**Genre**
![Genre](./media/genre.jpg)

**Movies**
![Movies](./media/movies.jpg)

**Movie Detail**
![Movie Detail](./media/movie_detail.jpg)

**Review**
![Review](./media/review.jpg)

**Videos**
![Videos](./media/videos.jpg)
