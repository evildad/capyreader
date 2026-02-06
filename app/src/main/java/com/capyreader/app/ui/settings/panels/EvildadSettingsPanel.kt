package com.capyreader.app.ui.settings.panels

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.capyreader.app.R
import com.capyreader.app.common.RowItem
import com.capyreader.app.ui.components.FormSection
import com.capyreader.app.ui.components.TextSwitch
import com.capyreader.app.ui.settings.PreferenceSelect
import com.capyreader.app.ui.theme.CapyTheme
import com.jocmp.capy.articles.SortOrder
import org.koin.androidx.compose.koinViewModel

@Composable
fun EvildadSettingsPanel(
    viewModel: EvildadSettingsViewModel = koinViewModel(),
) {
    EvildadSettingsPanelView(
        updatePullToRefreshDrawer = viewModel::updatePullToRefreshDrawer,
        enablePullToRefreshDrawer = viewModel.enablePullToRefreshDrawer,
        updateDoubleTapToStar = viewModel::updateDoubleTapToStar,
        enableDoubleTapToStar = viewModel.enableDoubleTapToStar,
        updateDoNotDimStarredArticles = viewModel::updateDoNotDimStarredArticles,
        doNotDimStarredArticles = viewModel.doNotDimStarredArticles,
        updateFetchSavedSearchArticles = viewModel::updateFetchSavedSearchArticles,
        enableFetchSavedSearchArticles = viewModel.enableFetchSavedSearchArticles,
        updateSavedSearchLabelToFetch = viewModel::updateSavedSearchLabelToFetch,
        savedSearchLabelToFetch = viewModel.savedSearchLabelToFetch,
        updateStarredSortOrder = viewModel::updateStarredSortOrder,
        starredSortOrder = viewModel.starredSortOrder,
    )
}

@Composable
private fun EvildadSettingsPanelView(
    updatePullToRefreshDrawer: (Boolean) -> Unit,
    enablePullToRefreshDrawer: Boolean,
    updateDoubleTapToStar: (Boolean) -> Unit,
    enableDoubleTapToStar: Boolean,
    updateDoNotDimStarredArticles: (Boolean) -> Unit,
    doNotDimStarredArticles: Boolean,
    updateFetchSavedSearchArticles: (Boolean) -> Unit,
    enableFetchSavedSearchArticles: Boolean,
    updateSavedSearchLabelToFetch: (String) -> Unit,
    savedSearchLabelToFetch: String,
    updateStarredSortOrder: (SortOrder) -> Unit,
    starredSortOrder: SortOrder,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.verticalScroll(rememberScrollState()),
    ) {
        FormSection(title = stringResource(R.string.settings_panel_evildad_title)) {
            Column {
                RowItem {
                    TextSwitch(
                        onCheckedChange = updatePullToRefreshDrawer,
                        checked = enablePullToRefreshDrawer,
                        title = stringResource(R.string.settings_evildad_pull_to_refresh_drawer_title),
                        subtitle = stringResource(R.string.settings_evildad_pull_to_refresh_drawer_subtitle)
                    )
                }

                RowItem {
                    TextSwitch(
                        onCheckedChange = updateDoubleTapToStar,
                        checked = enableDoubleTapToStar,
                        title = stringResource(R.string.settings_evildad_double_tap_to_star_title),
                        subtitle = stringResource(R.string.settings_evildad_double_tap_to_star_subtitle)
                    )
                }

                RowItem {
                    TextSwitch(
                        onCheckedChange = updateDoNotDimStarredArticles,
                        checked = doNotDimStarredArticles,
                        title = stringResource(R.string.settings_evildad_do_not_dim_starred_title),
                        subtitle = stringResource(R.string.settings_evildad_do_not_dim_starred_subtitle)
                    )
                }

                RowItem {
                    TextSwitch(
                        onCheckedChange = updateFetchSavedSearchArticles,
                        checked = enableFetchSavedSearchArticles,
                        title = stringResource(R.string.settings_evildad_fetch_saved_search_title),
                        subtitle = stringResource(R.string.settings_evildad_fetch_saved_search_subtitle)
                    )
                }

                if (enableFetchSavedSearchArticles) {
                    RowItem {
                        androidx.compose.material3.OutlinedTextField(
                            value = savedSearchLabelToFetch,
                            onValueChange = updateSavedSearchLabelToFetch,
                            label = { androidx.compose.material3.Text(stringResource(R.string.settings_evildad_saved_search_label_hint)) },
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                        )
                    }
                }

                PreferenceSelect(
                    selected = starredSortOrder,
                    update = updateStarredSortOrder,
                    options = SortOrder.entries,
                    label = R.string.settings_evildad_starred_sort_order_title,
                    optionText = { 
                        stringResource(
                            when (it) {
                                SortOrder.NEWEST_FIRST -> R.string.article_list_sort_newest_first
                                SortOrder.OLDEST_FIRST -> R.string.article_list_sort_oldest_first
                            }
                        )
                    }
                )
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Preview
@Composable
fun EvildadSettingsPanelPreview() {
    CapyTheme {
        EvildadSettingsPanelView(
            updatePullToRefreshDrawer = {},
            enablePullToRefreshDrawer = true,
            updateDoubleTapToStar = {},
            enableDoubleTapToStar = true,
            updateDoNotDimStarredArticles = {},
            doNotDimStarredArticles = true,
            updateFetchSavedSearchArticles = {},
            enableFetchSavedSearchArticles = false,
            updateSavedSearchLabelToFetch = {},
            savedSearchLabelToFetch = "",
            updateStarredSortOrder = {},
            starredSortOrder = SortOrder.OLDEST_FIRST,
        )
    }
}
