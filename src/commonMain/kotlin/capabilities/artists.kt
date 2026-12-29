package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.ArtistFeatureScope
import dev.brahmkshatriya.echo.models.EchoError
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.artist
import dev.brahmkshatriya.echo.models.asException
import dev.brahmkshatriya.echo.models.toFeedPage

fun artistsImpl(): ArtistFeatureScope<StandardFeedItem>.() -> Unit = {
    load { requested ->
        if (requested.id != SampleArtist.id) {
            throw EchoError.Custom("not_found", "Unknown artist: ${requested.id}").asException()
        }
        SampleArtist
    }
    feed { _ ->
        page { _, _ ->
            listOf(
                StandardFeedItem.TrackList(
                    id = "top",
                    title = "Top Tracks",
                    tracks = listOf(SampleTrack),
                ),
                StandardFeedItem.Section(
                    id = "albums",
                    title = "Albums",
                    items = listOf(SampleAlbum),
                ),
            ).toFeedPage()
        }
    }
}

val SampleArtist = artist("artist-1", "Example Artist") {
    subtitle = "Template Creator"
    bio = "Replace these sample models with live API calls via `http`."
}