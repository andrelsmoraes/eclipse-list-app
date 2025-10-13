package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.R
import andrelsmoraes.eclipselist.app.feature.eclipse.ui.component.EclipseViewLunarPenumbral
import andrelsmoraes.eclipselist.app.feature.eclipse.ui.component.EclipseViewLunarTotal
import andrelsmoraes.eclipselist.app.feature.eclipse.ui.component.EclipseViewSolarAnnular
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.datasource.CollectionPreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.util.UUID

/**
 * Composable function that sets up the route for the Eclipse List screen. It acts as the entry
 * point for displaying the list of eclipses through the [EclipseListScreen] composable.
 *
 * TODO configure navigation
 *
 * @param modifier Modifier to apply to the root composable.
 * @param viewModel The ViewModel responsible for managing the Eclipse List state. Defaults to a Hilt-injected ViewModel.
 */
@Composable
fun EclipseListRoute(
    modifier: Modifier = Modifier,
    viewModel: EclipseListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    EclipseListScreen(
        modifier = modifier,
        uiState = uiState,
        onTryAgain = viewModel::onLoadEclipses,
        onDismissError = viewModel::onDismissError
    )
}

/**
 * Composable function that displays the Eclipse List screen, including the top app bar, content
 * based on the current UI state, and error handling through a snackbar.
 *
 * @param modifier Modifier to apply to the root composable.
 * @param uiState The current UI state of the Eclipse List screen.
 * @param onTryAgain Callback function to be invoked when the user wants to retry loading data.
 * @param onDismissError Callback function to be invoked when the user dismisses an error message
 */
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun EclipseListScreen(
    modifier: Modifier = Modifier,
    uiState: EclipseListUiState,
    onTryAgain: () -> Unit,
    onDismissError: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycleOwner = LocalLifecycleOwner.current

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.eclipse_list_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
        ) {
            when (uiState) {
                is EclipseListUiState.Content -> {
                    EclipseList(
                        items = uiState.eclipses,
                        onItemClick = {},
                        modifier = Modifier.weight(1f)
                    )
                }

                is EclipseListUiState.Loading -> {
                    LoadingIndicator(modifier = Modifier.weight(1f))
                }

                is EclipseListUiState.Empty -> {
                    EmptyState(
                        modifier = Modifier.weight(1f),
                        onTryAgain = onTryAgain
                    )
                }
            }

            if (uiState.errorState != ErrorState.None) {
                ErrorSnackbar(
                    launchEffectKey = lifecycleOwner,
                    snackbarHostState = snackbarHostState,
                    onDismiss = onDismissError
                )
            }
        }
    }
}

@Composable
fun LoadingIndicator(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = stringResource(R.string.loading))
    }
}

@Composable
fun EmptyState(
    modifier: Modifier = Modifier,
    onTryAgain: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column {
            Text(text = stringResource(R.string.eclipse_list_empty))
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onTryAgain,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(text = stringResource(R.string.try_again))
            }
        }
    }
}

@Composable
fun ErrorSnackbar(
    launchEffectKey: Any,
    snackbarHostState: SnackbarHostState,
    onDismiss: () -> Unit = {}
) {
    val message = stringResource(R.string.eclipse_list_error_generic)
    LaunchedEffect(launchEffectKey) {
        val result = snackbarHostState.showSnackbar(
            message = message,
            withDismissAction = true
        )
        if (result == SnackbarResult.Dismissed) {
            onDismiss()
        }
    }
}

@Composable
fun EclipseList(
    modifier: Modifier = Modifier,
    items: List<EclipseUiItem>,
    onItemClick: (EclipseUiItem) -> Unit
) {
    Column(modifier = modifier) {
        items.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(item) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item.typeIcon()
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = item.typeText)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = item.date)
                }
            }
        }
    }
}

class UiStatePreviewProvider : CollectionPreviewParameterProvider<EclipseListUiState>(
    collection = listOf(
        EclipseListUiState.Content(
            eclipses = listOf(
                EclipseUiItem(
                    id = UUID.randomUUID(),
                    date = "2024-04-08",
                    typeText = "Solar (Annular)",
                    typeIcon = { EclipseViewSolarAnnular() }
                ),
                EclipseUiItem(
                    id = UUID.randomUUID(),
                    date = "2024-10-02",
                    typeText = "Lunar (Total)",
                    typeIcon = { EclipseViewLunarTotal() }
                ),
                EclipseUiItem(
                    id = UUID.randomUUID(),
                    date = "2024-10-02",
                    typeText = "Lunar (Penumbral)",
                    typeIcon = { EclipseViewLunarPenumbral() }
                )
            )
        ),
        EclipseListUiState.Empty(),
        EclipseListUiState.Loading,
    )
)

@Preview
@Composable
fun EclipseListScreenPreview(
    @PreviewParameter(UiStatePreviewProvider::class) uiState: EclipseListUiState
) {
    EclipseListScreen(
        modifier = Modifier
            .background(Color.White),
        uiState = uiState,
        onTryAgain = {},
        onDismissError = {}
    )
}
