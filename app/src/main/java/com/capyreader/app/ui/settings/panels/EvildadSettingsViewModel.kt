package com.capyreader.app.ui.settings.panels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.capyreader.app.preferences.AppPreferences
import com.jocmp.capy.Account
import com.jocmp.capy.articles.SortOrder

class EvildadSettingsViewModel(
    private val account: Account,
    private val appPreferences: AppPreferences
) : ViewModel() {
    var enablePullToRefreshDrawer by mutableStateOf(appPreferences.evildadOptions.enablePullToRefreshDrawer.get())
        private set

    var enableDoubleTapToStar by mutableStateOf(appPreferences.evildadOptions.enableDoubleTapToStar.get())
        private set

    var doNotDimStarredArticles by mutableStateOf(appPreferences.evildadOptions.doNotDimStarredArticles.get())
        private set

    var enableFetchSavedSearchArticles by mutableStateOf(appPreferences.evildadOptions.enableFetchSavedSearchArticles.get())
        private set

    var savedSearchLabelToFetch by mutableStateOf(appPreferences.evildadOptions.savedSearchLabelToFetch.get())
        private set

    var starredSortOrder by mutableStateOf(appPreferences.articleListOptions.starredSortOrder.get())
        private set

    fun updatePullToRefreshDrawer(enabled: Boolean) {
        enablePullToRefreshDrawer = enabled
        appPreferences.evildadOptions.enablePullToRefreshDrawer.set(enabled)
    }

    fun updateDoubleTapToStar(enabled: Boolean) {
        enableDoubleTapToStar = enabled
        appPreferences.evildadOptions.enableDoubleTapToStar.set(enabled)
    }

    fun updateDoNotDimStarredArticles(enabled: Boolean) {
        doNotDimStarredArticles = enabled
        appPreferences.evildadOptions.doNotDimStarredArticles.set(enabled)
    }

    fun updateFetchSavedSearchArticles(enabled: Boolean) {
        enableFetchSavedSearchArticles = enabled
        appPreferences.evildadOptions.enableFetchSavedSearchArticles.set(enabled)
        account.preferences.enableFetchSavedSearchArticles.set(enabled)
    }

    fun updateSavedSearchLabelToFetch(label: String) {
        savedSearchLabelToFetch = label
        appPreferences.evildadOptions.savedSearchLabelToFetch.set(label)
        account.preferences.savedSearchLabelToFetch.set(label)
    }

    fun updateStarredSortOrder(sortOrder: SortOrder) {
        starredSortOrder = sortOrder
        appPreferences.articleListOptions.starredSortOrder.set(sortOrder)
    }
}
