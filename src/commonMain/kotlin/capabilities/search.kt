package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.SearchFeatureScope
import dev.brahmkshatriya.echo.models.QuickSearchItem
import dev.brahmkshatriya.echo.models.StandardFeedItem
import dev.brahmkshatriya.echo.models.Tab
import dev.brahmkshatriya.echo.models.toFeedPage

fun searchImpl(): SearchFeatureScope<StandardFeedItem>.() -> Unit = {
    suggestions {
        load { query ->
            val trimmed = query.trim()
            if (trimmed.isEmpty()) emptyList()
            else listOf(
                QuickSearchItem.Query(trimmed),
                QuickSearchItem.Media(SampleTrack),
            )
        }
        delete { }
    }
    feed { query ->
        tabs("all" to "All", "tracks" to "Tracks", "albums" to "Albums", "artists" to "Artists")
        page { tab, _ ->
            searchResult(query, tab).toFeedPage()
        }
    }
}

fun searchResult(query: String, tab: Tab?): List<StandardFeedItem.Media> {
    val matchesTrack = query.isEmpty() || SampleTrack.title.contains(query, ignoreCase = true)
    val matchesAlbum = query.isEmpty() || SampleAlbum.title.contains(query, ignoreCase = true)
    val matchesArtist = query.isEmpty() || SampleArtist.name.contains(query, ignoreCase = true)
    return when (tab?.id) {
        "tracks" -> if (matchesTrack) listOf(StandardFeedItem.Media(SampleTrack)) else emptyList()
        "albums" -> if (matchesAlbum) listOf(StandardFeedItem.Media(SampleAlbum)) else emptyList()
        "artists" -> if (matchesArtist) listOf(StandardFeedItem.Media(SampleArtist)) else emptyList()
        else -> buildList {
            if (matchesTrack) add(StandardFeedItem.Media(SampleTrack))
            if (matchesAlbum) add(StandardFeedItem.Media(SampleAlbum))
            if (matchesArtist) add(StandardFeedItem.Media(SampleArtist))
        }
    }
}