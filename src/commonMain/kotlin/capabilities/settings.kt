package dev.brahmkshatriya.echo.extension.capabilities

import dev.brahmkshatriya.echo.dsl.EchoScope
import dev.brahmkshatriya.echo.dsl.EchoStorage
import dev.brahmkshatriya.echo.models.ChoiceOption
import dev.brahmkshatriya.echo.models.StandardFeedItem

data class ExtensionPreferences(
    val highQuality: () -> Boolean,
    val region: () -> String,
)

fun EchoScope<StandardFeedItem>.settingsHighQuality() =
    settings.switch(
        key = "high_quality",
        title = "Prefer High Quality",
        default = true,
        summary = "Request the highest bitrate stream available.",
    )

fun EchoScope<StandardFeedItem>.settingsRegion() =
    settings.choice(
        key = "region",
        title = "Region",
        options = listOf(
            ChoiceOption("global", "Global"),
            ChoiceOption("us", "United States"),
        ),
        default = "global",
        summary = "Catalog storefront region.",
    )

fun EchoScope<StandardFeedItem>.settingsClearCache() =
    settings.action(
        key = "clear_cache",
        title = "Clear Cache",
        summary = "Remove cached extension data.",
    ) {
        storage.delete(EchoStorage.StorageArea.Cache, "home.json")
        messages.show("Cache cleared")
    }