package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.PlaylistFeatureScope
import dev.brahmkshatriya.echo.models.EchoError
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.asException
import dev.brahmkshatriya.echo.models.playlist
import dev.brahmkshatriya.echo.models.toFeedPage

fun playlistsImpl(): PlaylistFeatureScope<StandardFeedItem>.() -> Unit = {
    load { requested ->
        if (requested.id != SamplePlaylist.id) {
            throw EchoError
                .Custom("not_found", "Unknown playlist: ${requested.id}")
                .asException()
        }
        SamplePlaylist
    }
    tracks { _, _ -> listOf(SampleTrack).toFeedPage() }
}

val SamplePlaylist = playlist("playlist-1", "Example Mix") {
    authors = listOf(SampleArtist)
    description = "Starter playlist served by the Echo Wasm extension template."
    trackCount = 1L
    durationMs = 180_000L
}