package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

sealed class EclipseListUiState {

    object Loading : EclipseListUiState()
    object Empty : EclipseListUiState()
    data class Success(val eclipses: List<EclipseUiItem>) : EclipseListUiState()
}
