package com.rithik.openseed.core.source

import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SourceInfo
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.ParsedQuery

/**
 * A legitimate content index. To add a new source: implement this interface using the
 * publisher's official API or feed, and register it in [Sources.all].
 */
interface TorrentSource {
    val info: SourceInfo

    /**
     * @param fuzzy when true the source should be more tolerant (typos, partial words).
     * @param categories restricts results to these categories (empty = all).
     */
    suspend fun search(query: ParsedQuery, fuzzy: Boolean, categories: Set<Category>, limit: Int): List<TorrentResult>

    /** Popular items in a category (home screen). */
    suspend fun browse(category: Category, limit: Int): List<TorrentResult> = emptyList()

    /** Fill in details that the search API does not return (files, description, info-hash, seeders). */
    suspend fun enrich(result: TorrentResult): TorrentResult = result

    fun handles(categories: Set<Category>): Boolean = categories.isEmpty() || categories.any { it in info.categories }
}
