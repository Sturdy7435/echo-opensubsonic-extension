package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.AlbumFeatureScope
import dev.brahmkshatriya.echo.models.EchoError
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.album
import dev.brahmkshatriya.echo.models.asException
import dev.brahmkshatriya.echo.models.toFeedPage

fun albumsImpl(): AlbumFeatureScope<StandardFeedItem>.() -> Unit = {
    load { requested ->
        if (requested.id != SampleAlbum.id) {
            throw EchoError.Custom("not_found", "Unknown album: ${requested.id}").asException()
        }
        SampleAlbum
    }
    tracks { _, _ -> listOf(SampleTrack).toFeedPage() }
}

val SampleAlbum = album("album-1", "Example Album") {
    artists = listOf(SampleArtist)
    trackCount = 1L
    durationMs = 180_000L
}