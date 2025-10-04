package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


//TODO navigation
@Composable
fun EclipseListRoute(
    modifier: Modifier = Modifier,
    viewModel: EclipseListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    EclipseListScreen(
        modifier = modifier,
        uiState = uiState
    )
}

@Composable
fun EclipseListScreen(
    modifier: Modifier = Modifier,
    uiState: EclipseListUiState
) {
    when(uiState) {
        is EclipseListUiState.Loading -> {
            LoadingIndicator(modifier = modifier)
        }
        is EclipseListUiState.Empty -> {
            EmptyState(modifier = modifier)
        }
        is EclipseListUiState.Success -> {
            EclipseList(
                items = uiState.eclipses,
                onItemClick = {},
                modifier = modifier
            )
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
fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = stringResource(R.string.eclipse_list_empty))
    }
}

@Composable
fun EclipseList(
    items: List<EclipseUiItem>,
    onItemClick: (EclipseUiItem) -> Unit,
    modifier: Modifier = Modifier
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
                Column {
                    Text(text = stringResource(item.typeRes))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = item.date)
                }
            }
        }
    }
}