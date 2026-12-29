package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.Extension
import dev.brahmkshatriya.echo.dsl.extension
import dev.brahmkshatriya.echo.extension.capabilities.ExtensionPreferences
import dev.brahmkshatriya.echo.extension.capabilities.albumsImpl
import dev.brahmkshatriya.echo.extension.capabilities.artistsImpl
import dev.brahmkshatriya.echo.extension.capabilities.homeImpl
import dev.brahmkshatriya.echo.extension.capabilities.playlistsImpl
import dev.brahmkshatriya.echo.extension.capabilities.searchImpl
import dev.brahmkshatriya.echo.extension.capabilities.settingsClearCache
import dev.brahmkshatriya.echo.extension.capabilities.settingsHighQuality
import dev.brahmkshatriya.echo.extension.capabilities.settingsRegion
import dev.brahmkshatriya.echo.extension.capabilities.tracksImpl

@Extension
val opensubsonic = extension {
    val highQuality by settingsHighQuality()
    val region by settingsRegion()
    settingsClearCache()
    val preferences = ExtensionPreferences(
        highQuality = highQuality::value,
        region = region::value,
    )

    home(homeImpl())
    search(searchImpl())

    tracks(tracksImpl())
    albums(albumsImpl())
    artists(artistsImpl())
    playlists(playlistsImpl())

    onStart {
        log.info(
            "Started ${info.name} v${info.version} (region=${preferences.highQuality}, "
                    + "hq=${preferences.region})",
        )
    }
}