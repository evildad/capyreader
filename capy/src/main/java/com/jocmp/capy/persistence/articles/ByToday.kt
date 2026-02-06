package com.jocmp.capy.persistence.articles

import app.cash.sqldelight.Query
import com.jocmp.capy.AccountPreferences
import com.jocmp.capy.Article
import com.jocmp.capy.ArticleStatus
import com.jocmp.capy.MarkRead
import com.jocmp.capy.articles.SortOrder
import com.jocmp.capy.db.Database
import com.jocmp.capy.persistence.listMapper
import com.jocmp.capy.persistence.toStatusPair
import java.time.OffsetDateTime

class ByToday(
    private val database: Database,
    private val preferences: AccountPreferences,
) {
    fun all(
        status: ArticleStatus,
        query: String? = null,
        limit: Long,
        offset: Long,
        sortOrder: SortOrder,
        since: OffsetDateTime?,
    ): Query<Article> {
        val (read, starred) = status.toStatusPair
        val newestFirst = isNewestFirst(sortOrder)

        // Get the saved search ID from preference
        val savedSearchID = getSavedSearchID()

        return if (starred == true && savedSearchID != null) {
            // When viewing starred + today, filter by saved search label
            database.articlesByStatusQueries.allWithLabel(
                read = read,
                starred = starred,
                limit = limit,
                offset = offset,
                query = query,
                lastReadAt = mapLastRead(read, since),
                publishedSince = mapTodayStartDate(),
                newestFirst = newestFirst,
                savedSearchID = savedSearchID,
                mapper = ::listMapper
            )
        } else {
            // Normal today view for All/Unread
            database.articlesByStatusQueries.all(
                read = read,
                starred = starred,
                limit = limit,
                offset = offset,
                query = query,
                lastReadAt = mapLastRead(read, since),
                publishedSince = mapTodayStartDate(),
                newestFirst = newestFirst,
                mapper = ::listMapper
            )
        }
    }

    fun unreadArticleIDs(
        status: ArticleStatus,
        range: MarkRead,
        sortOrder: SortOrder,
        query: String?,
    ): Query<String> {
        val (_, starred) = status.toStatusPair
        val (afterArticleID, beforeArticleID) = range.toPair

        return database.articlesByStatusQueries.findArticleIDs(
            starred = starred,
            afterArticleID = afterArticleID,
            beforeArticleID = beforeArticleID,
            publishedSince = mapTodayStartDate(),
            newestFirst = isNewestFirst(sortOrder),
            query = query,
        )
    }

    fun count(
        status: ArticleStatus,
        query: String? = null,
        since: OffsetDateTime?
    ): Query<Long> {
        val (read, starred) = status.toStatusPair

        // Get the saved search ID from preference
        val savedSearchID = getSavedSearchID()

        return if (starred == true && savedSearchID != null) {
            // Count starred today with saved search label
            database.articlesByStatusQueries.countAllWithLabel(
                read = read,
                starred = starred,
                query = query,
                lastReadAt = mapLastRead(read, since),
                publishedSince = mapTodayStartDate(),
                savedSearchID = savedSearchID
            )
        } else {
            // Normal today count
            database.articlesByStatusQueries.countAll(
                read = read,
                starred = starred,
                query = query,
                lastReadAt = mapLastRead(read, since),
                publishedSince = mapTodayStartDate()
            )
        }
    }

    private fun mapLastRead(read: Boolean?, since: OffsetDateTime?): Long? {
        return if (read == true && since != null) {
            since.toEpochSecond()
        } else {
            null
        }
    }

    private fun mapTodayStartDate(): Long {
        return OffsetDateTime.now().toLocalDate().atStartOfDay()
            .atOffset(OffsetDateTime.now().offset).toEpochSecond()
    }

    private fun isNewestFirst(sortOrder: SortOrder) = when (sortOrder) {
        SortOrder.NEWEST_FIRST -> true
        SortOrder.OLDEST_FIRST -> false
    }

    // Helper to find the saved search ID from preference
    private fun getSavedSearchID(): String? {
        val labelName = preferences.savedSearchLabelToFetch.get()
        if (labelName.isBlank()) {
            return null
        }
        
        return database.saved_searchesQueries.all()
            .executeAsList()
            .find { it.name == labelName }
            ?.id
    }
}

private val MarkRead.toPair
    get() = when (this) {
        is MarkRead.After -> Pair(articleID, null)
        is MarkRead.Before -> Pair(null, articleID)
        is MarkRead.All -> Pair(null, null)
    }