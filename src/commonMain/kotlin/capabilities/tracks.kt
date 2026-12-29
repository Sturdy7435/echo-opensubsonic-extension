package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.TrackFeatureScope
import dev.brahmkshatriya.echo.models.EchoError
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.asException
import dev.brahmkshatriya.echo.models.toStreamMedia
import dev.brahmkshatriya.echo.models.track

fun tracksImpl(): TrackFeatureScope<StandardFeedItem>.() -> Unit = {
    load { requested ->
        if (requested.id != SampleTrack.id) {
            throw EchoError.Custom("not_found", "Unknown track: ${requested.id}").asException()
        }
        SampleTrack
    }
    stream { track, streamable ->
        "https://example.com/audio/${track.id}/${streamable.id}-320.mp3".toStreamMedia(
            mimeType = "audio/mpeg",
        )
    }
}

val SampleTrack = track("track-1", "Example Song") {
    artists = listOf(SampleArtist)
    album = SampleAlbum
    durationMs = 180_000L
    streamable(id = "default", quality = 320, label = "MP3 320k", bitrate = 320)
}