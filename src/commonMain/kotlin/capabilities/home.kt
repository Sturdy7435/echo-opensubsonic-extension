package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.FeedFeatureScope
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.toFeedPage

fun homeImpl(): FeedFeatureScope<StandardFeedItem>.() -> Unit = {
    feed {
        tabs("discover" to "Discover", "playlists" to "Playlists")
        page { tab, _ ->
            val items = when (tab?.id) {
                "playlists" -> listOf(
                    StandardFeedItem.Section(
                        id = "featured-playlists",
                        title = "Featured Playlists",
                        items = listOf(SamplePlaylist),
                    ),
                )

                else -> listOf(
                    StandardFeedItem.TrackList(
                        id = "trending",
                        title = "Trending",
                        tracks = listOf(SampleTrack),
                    ),
                    StandardFeedItem.Section(
                        id = "albums",
                        title = "Albums",
                        items = listOf(SampleAlbum),
                    ),
                )
            }
            items.toFeedPage()
        }
    }
}