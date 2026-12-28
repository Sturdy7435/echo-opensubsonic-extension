plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.0.0"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.opensubsonic"
    version = "0.1.0"
    versionCode = 100
    minEchoVersion = "0.1.0"
    author("Sturdy7435", "https://github.com/Sturdy7435")
    repoUrl = "https://github.com/Sturdy7435/echo-opensubsonic-extension"
    license = "GPL-3.0"

    extension("opensubsonic") {
        name = "OpenSubsonic"
        description = "Stream music from your OpenSubsonic server."
        icon = "icon.png"
        tags("music", "opensubsonic", "subsonic", "navidrome")

        permissions {
            // OpenSubsonic servers may be hosted on any domain.
            http("*")
        }
    }
}
