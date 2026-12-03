package com.rithik.openseed.core.model

import kotlinx.serialization.Serializable

@Serializable
enum class Category(val label: String) {
    BOOKS("Books"),
    AUDIOBOOKS("Audiobooks"),
    MOVIES("Movies"),
    TV("TV shows"),
    MUSIC("Music"),
    DOCUMENTARIES("Documentaries"),
    EDUCATION("Education"),
    SOFTWARE("Software"),
    OTHER("Other");
}

/** How we know the content can actually be downloaded. */
@Serializable
enum class Availability(val label: String) {
    /** The publisher serves the files over HTTPS web seeds, so the torrent always completes. */
    WEB_SEED("Web-seeded by publisher"),
    /** A tracker scrape returned at least one seeder. */
    SEEDED("Seeders found"),
    /** A tracker scrape returned zero seeders. */
    NO_SEEDS("No seeders right now"),
    UNKNOWN("Not checked");
}

@Serializable
data class TorrentFile(val path: String, val size: Long)

@Serializable
data class TorrentResult(
    /** Unique id: "<sourceId>:<key>". */
    val id: String,
    val sourceId: String,
    val sourceName: String,
    val title: String,
    val creator: String? = null,
    val narrator: String? = null,
    val category: Category = Category.OTHER,
    val year: Int? = null,
    val language: String? = null,
    val formats: List<String> = emptyList(),
    val sizeBytes: Long? = null,
    val seeders: Int? = null,
    val leechers: Int? = null,
    val infoHash: String? = null,
    val magnet: String? = null,
    val torrentUrl: String? = null,
    val detailsUrl: String? = null,
    val thumbnailUrl: String? = null,
    val description: String? = null,
    val license: String? = null,
    /** Download count reported by the source (popularity signal). */
    val popularity: Long? = null,
    val availability: Availability = Availability.UNKNOWN,
    val publishedEpochSec: Long? = null,
    val subjects: List<String> = emptyList(),
    val resolution: String? = null,
    val audioQuality: String? = null,
    val trackers: List<String> = emptyList(),
    val files: List<TorrentFile> = emptyList(),
    /** Key used to merge the same item coming from different sources (e.g. "ia:<identifier>"). */
    val canonicalKey: String? = null,
    /** Sources that returned this same item (after de-duplication). */
    val alsoFoundIn: List<String> = emptyList(),
    /** Other editions / recordings / language versions of the same work. */
    val editions: List<TorrentResult> = emptyList(),
    /** Relevance score assigned by the ranker (0..1). */
    val relevance: Double = 0.0,
)

enum class SortOrder(val label: String) {
    RELEVANCE("Most relevant"),
    SEEDERS("Most seeders"),
    NEWEST("Newest"),
    SMALLEST("Smallest size"),
    LARGEST("Largest size"),
}

data class SearchFilters(
    val categories: Set<Category> = emptySet(),
    val languages: Set<String> = emptySet(),
    val formats: Set<String> = emptySet(),
    val minSizeBytes: Long? = null,
    val maxSizeBytes: Long? = null,
    val resolutions: Set<String> = emptySet(),
    val yearFrom: Int? = null,
    val yearTo: Int? = null,
    val minSeeders: Int? = null,
    val maxLeechers: Int? = null,
    val sources: Set<String> = emptySet(),
    val audioQualities: Set<String> = emptySet(),
    /** Results whose availability is WEB_SEED pass seeder filters (they never run out of seeds). */
    val webSeedCountsAsSeeded: Boolean = true,
) {
    val activeCount: Int
        get() = listOf(
            categories.isNotEmpty(), languages.isNotEmpty(), formats.isNotEmpty(),
            minSizeBytes != null || maxSizeBytes != null, resolutions.isNotEmpty(),
            yearFrom != null || yearTo != null, minSeeders != null, maxLeechers != null,
            sources.isNotEmpty(), audioQualities.isNotEmpty(),
        ).count { it }
}

/** Facet values present in a result set, used to build the filter UI. */
data class Facets(
    val categories: List<Category>,
    val languages: List<String>,
    val formats: List<String>,
    val resolutions: List<String>,
    val audioQualities: List<String>,
    val sources: List<Pair<String, String>>,
    val minYear: Int?,
    val maxYear: Int?,
)

data class SourceInfo(
    val id: String,
    val name: String,
    val homepage: String,
    val categories: Set<Category>,
    /** Why the content from this source is legal to download. */
    val legalBasis: String,
)

data class SourceOutcome(val source: SourceInfo, val count: Int, val error: String?, val millis: Long)

data class SearchResponse(
    val query: String,
    val results: List<TorrentResult>,
    val facets: Facets,
    /** True when no exact matches were found and typo-tolerant matching was used. */
    val usedFuzzy: Boolean,
    val outcomes: List<SourceOutcome>,
    val duplicatesMerged: Int,
    /** Books/works matching the query from the catalog, with legal ways to read, borrow or buy them. */
    val catalog: List<com.rithik.openseed.core.source.CatalogEntry> = emptyList(),
    /** Catalog lookup status (null = not configured). */
    val catalogOutcome: SourceOutcome? = null,
)

data class Suggestion(val text: String, val kind: Kind, val detail: String? = null) {
    enum class Kind { HISTORY, TITLE, WIKIPEDIA }
}

data class RecommendationSection(val title: String, val items: List<TorrentResult>)
