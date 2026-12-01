package com.beyondperception.rygg.feature.library.ui.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.components.RyggProfileAction
import com.beyondperception.rygg.core.ui.components.RyggTopAppBar
import com.beyondperception.rygg.core.ui.components.RyggTopBarAction
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme
import com.beyondperception.rygg.core.ui.utils.rememberFilePicker
import com.beyondperception.rygg.feature.auth.domain.Discipline
import com.beyondperception.rygg.feature.library.domain.GpxFileEntry
import com.beyondperception.rygg.feature.library.ui.components.DeleteEntryDialog
import com.beyondperception.rygg.feature.library.ui.components.DeleteFolderDialog
import com.beyondperception.rygg.feature.library.ui.components.FolderEditorSheet
import com.beyondperception.rygg.feature.library.ui.components.GpxFileEntryList
import com.beyondperception.rygg.feature.library.ui.components.ImportDisciplineSheet
import com.beyondperception.rygg.feature.library.ui.components.LibraryAddSheet
import com.beyondperception.rygg.feature.library.ui.components.LibraryDisciplineBar
import com.beyondperception.rygg.feature.library.ui.components.LibraryEmptyState
import com.beyondperception.rygg.feature.library.ui.components.LibraryErrorState
import com.beyondperception.rygg.feature.library.ui.components.LibraryListHeader
import com.beyondperception.rygg.feature.library.ui.components.LibraryLoadingState
import com.beyondperception.rygg.feature.library.ui.components.LibraryNoMatchesState
import com.beyondperception.rygg.feature.library.ui.components.LibrarySearchBar
import com.beyondperception.rygg.feature.library.ui.components.RenameFolderDialog
import com.beyondperception.rygg.feature.library.ui.paramproviders.LibraryParamsProvider
import com.beyondperception.rygg.feature.library.ui.viewmodel.GpxFilesLoadingState
import com.beyondperception.rygg.feature.library.ui.viewmodel.LibraryUiState

@Composable
fun LibraryScreen(params: LibraryScreenParams) {
    var showAddSheet by remember { mutableStateOf(false) }
    var showImportSheet by remember { mutableStateOf(false) }
    var pendingDiscipline by remember { mutableStateOf(Discipline.HIKE) }
    var pendingDelete by remember { mutableStateOf<GpxFileEntry?>(null) }
    var isSearchOpen by remember { mutableStateOf(params.uiState.searchQuery.isNotEmpty()) }
    var expandedFolders by remember { mutableStateOf(emptySet<String>()) }
    var showFolderEditor by remember { mutableStateOf(false) }
    var renamingFolder by remember { mutableStateOf<String?>(null) }
    var pendingFolderDelete by remember { mutableStateOf<String?>(null) }
    val launchFilePicker = rememberFilePicker(
        onFilePicked = { uri -> params.onImport(uri, pendingDiscipline) }
    )

    Scaffold(
        topBar = {
            RyggTopAppBar(
                title = stringResource(R.string.library_title),
                actions = {
                    if (!isSearchOpen && !params.uiState.isLibraryEmpty) {
                        RyggTopBarAction(
                            icon = Icons.Outlined.Search,
                            contentDescription = stringResource(R.string.library_search),
                            onClick = { isSearchOpen = true }
                        )
                        Spacer(Modifier.size(RyggTheme.dimens.commonSpacing4))
                    }
                    RyggTopBarAction(
                        icon = Icons.Outlined.Add,
                        contentDescription = stringResource(R.string.library_add_title),
                        onClick = {
                            if (params.uiState.isLibraryEmpty) showImportSheet = true else showAddSheet = true
                        }
                    )
                    Spacer(Modifier.size(RyggTheme.dimens.commonSpacing4))
                    RyggProfileAction(onClick = params.onOpenProfile)
                    Spacer(Modifier.size(RyggTheme.dimens.commonSpacing8))
                }
            )
        }
    ) { innerPadding ->
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(RyggTheme.getColor(RyggColor.SurfaceDim))
                    .padding(innerPadding)
            ) {
                if (isSearchOpen) {
                    LibrarySearchBar(
                        query = params.uiState.searchQuery,
                        onQueryChange = params.onSearchQueryChange,
                        onClose = {
                            isSearchOpen = false
                            params.onSearchQueryChange("")
                        }
                    )
                }
                LibraryDisciplineBar(
                    disciplines = Discipline.entries,
                    selectedDiscipline = params.uiState.selectedDiscipline,
                    onDisciplineSelected = params.onDisciplineSelected
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    when (val state = params.uiState.gpxFilesLoadingState) {
                        is GpxFilesLoadingState.Loading -> LibraryLoadingState()
                        is GpxFilesLoadingState.Error -> LibraryErrorState(state.errorMessage)
                        is GpxFilesLoadingState.GpxFilesLoaded ->
                            LoadedContent(
                                state = state,
                                uiState = params.uiState,
                                params = params,
                                expandedFolders = if (params.uiState.isFiltering) {
                                    state.folders.map { it.name }.toSet()
                                } else {
                                    expandedFolders
                                },
                                onToggleFolder = { name ->
                                    expandedFolders = if (name in expandedFolders) expandedFolders - name else expandedFolders + name
                                },
                                onRenameFolder = { name -> renamingFolder = name },
                                onDeleteFolder = { name -> pendingFolderDelete = name },
                                onRequestDelete = { entry -> pendingDelete = entry },
                                onImport = { showImportSheet = true }
                            )
                    }
                }
            }
            pendingDelete?.let { entry ->
                DeleteEntryDialog(
                    entryName = entry.name,
                    onConfirm = {
                        pendingDelete = null
                        params.onDeleteEntry(entry)
                    },
                    onCancel = { pendingDelete = null }
                )
            }
            pendingFolderDelete?.let { name ->
                DeleteFolderDialog(
                    folderName = name,
                    onConfirm = {
                        pendingFolderDelete = null
                        expandedFolders = expandedFolders - name
                        params.onDeleteFolder(name)
                    },
                    onCancel = { pendingFolderDelete = null }
                )
            }
            renamingFolder?.let { name ->
                RenameFolderDialog(
                    currentName = name,
                    onConfirm = { newName ->
                        renamingFolder = null
                        if (name in expandedFolders) expandedFolders = expandedFolders - name + newName.trim()
                        params.onRenameFolder(name, newName)
                    },
                    onCancel = { renamingFolder = null }
                )
            }
        }
    }

    if (showAddSheet) {
        LibraryAddSheet(
            onImportRoute = {
                showAddSheet = false
                showImportSheet = true
            },
            onNewFolder = {
                showAddSheet = false
                showFolderEditor = true
            },
            onDismiss = { showAddSheet = false }
        )
    }

    val externalImportUri = params.pendingImportUri
    if (externalImportUri != null) {
        ImportDisciplineSheet(
            onDisciplinePicked = { discipline ->
                params.onPendingImportConsumed()
                params.onImport(externalImportUri, discipline)
            },
            onDismiss = params.onPendingImportConsumed
        )
    } else if (showImportSheet) {
        ImportDisciplineSheet(
            onDisciplinePicked = { discipline ->
                pendingDiscipline = discipline
                showImportSheet = false
                launchFilePicker()
            },
            onDismiss = { showImportSheet = false }
        )
    }

    if (showFolderEditor) {
        FolderEditorSheet(
            routes = params.uiState.allRoutes,
            onSave = { name, entryIds ->
                showFolderEditor = false
                expandedFolders = expandedFolders + name.trim()
                params.onCreateFolder(name, entryIds)
            },
            onDismiss = { showFolderEditor = false }
        )
    }
}

@Composable
private fun LoadedContent(
    state: GpxFilesLoadingState.GpxFilesLoaded,
    uiState: LibraryUiState,
    params: LibraryScreenParams,
    expandedFolders: Set<String>,
    onToggleFolder: (String) -> Unit,
    onRenameFolder: (String) -> Unit,
    onDeleteFolder: (String) -> Unit,
    onRequestDelete: (GpxFileEntry) -> Unit,
    onImport: () -> Unit
) {
    if (uiState.isLibraryEmpty) {
        LibraryEmptyState(onImport = onImport)
        return
    }
    Column(modifier = Modifier.fillMaxSize()) {
        LibraryListHeader(
            activityCount = state.routeCount,
            sortMode = uiState.sortMode,
            favoritesOnly = uiState.favoritesOnly,
            selectedSource = uiState.selectedSource,
            onToggleSort = params.onToggleSort,
            onToggleFavoritesFilter = params.onToggleFavoritesFilter,
            onCycleSourceFilter = params.onCycleSourceFilter
        )
        if (state.routeCount == 0) {
            LibraryNoMatchesState()
        } else {
            GpxFileEntryList(
                folders = state.folders,
                expandedFolders = expandedFolders,
                entries = state.gpxFilesEntries,
                sortMode = uiState.sortMode,
                onToggleFolder = onToggleFolder,
                onRenameFolder = onRenameFolder,
                onDeleteFolder = onDeleteFolder,
                onEntryClick = params.onEntryClick,
                onFavoriteClick = params.onFavoriteClick,
                onDeleteEntry = onRequestDelete
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LibraryScreenPreview(
    @PreviewParameter(LibraryParamsProvider::class) params: LibraryScreenParams
) {
    RyggTheme {
        LibraryScreen(params = params)
    }
}

data class LibraryScreenParams(
    val uiState: LibraryUiState,
    val onImport: (Uri, Discipline) -> Unit,
    val onEntryClick: (GpxFileEntry) -> Unit,
    val onFavoriteClick: (GpxFileEntry) -> Unit,
    val onDeleteEntry: (GpxFileEntry) -> Unit,
    val onDisciplineSelected: (Discipline?) -> Unit,
    val onCreateFolder: (String, Set<Long>) -> Unit,
    val onRenameFolder: (String, String) -> Unit,
    val onDeleteFolder: (String) -> Unit,
    val onSearchQueryChange: (String) -> Unit,
    val onToggleSort: () -> Unit,
    val onToggleFavoritesFilter: () -> Unit,
    val onCycleSourceFilter: () -> Unit,
    val onOpenProfile: () -> Unit,
    val pendingImportUri: Uri? = null,
    val onPendingImportConsumed: () -> Unit = {},
)
