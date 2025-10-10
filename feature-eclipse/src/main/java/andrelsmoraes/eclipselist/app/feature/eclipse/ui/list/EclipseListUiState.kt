package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

sealed class EclipseListUiState(open val errorState: ErrorState = ErrorState.None) {

    abstract fun copyErrorState(errorState: ErrorState): EclipseListUiState

    object Loading : EclipseListUiState() {
        override fun copyErrorState(errorState: ErrorState): EclipseListUiState = this
    }
    data class Empty(
        override val errorState: ErrorState = ErrorState.None
    ) : EclipseListUiState() {
        override fun copyErrorState(errorState: ErrorState): EclipseListUiState =
            this.copy(errorState = errorState)
    }

    data class Content(
        val eclipses: List<EclipseUiItem>,
        override val errorState: ErrorState = ErrorState.None
    ) : EclipseListUiState() {
        override fun copyErrorState(errorState: ErrorState): EclipseListUiState =
            this.copy(errorState = errorState)
    }
}

sealed class ErrorState {
    object None : ErrorState()
    object Generic : ErrorState()
}
