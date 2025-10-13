package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

/**
 * Represents the different UI states for the Eclipse List screen.
 *
 * @property errorState The current error state associated with the UI state.
 */
sealed class EclipseListUiState(open val errorState: ErrorState = ErrorState.None) {

    /**
     * Creates a copy of the current UI state with a new error state.
     *
     * @param errorState The new error state to be applied.
     * @return A new instance of the UI state with the updated error state.
     */
    abstract fun copyErrorState(errorState: ErrorState): EclipseListUiState

    /**
     * Represents the loading state of the UI.
     */
    object Loading : EclipseListUiState() {
        override fun copyErrorState(errorState: ErrorState): EclipseListUiState = this
    }

    /**
     * Represents an empty state of the UI, where no data is available.
     *
     * @property errorState The current error state associated with the empty state.
     */
    data class Empty(
        override val errorState: ErrorState = ErrorState.None
    ) : EclipseListUiState() {
        override fun copyErrorState(errorState: ErrorState): EclipseListUiState =
            this.copy(errorState = errorState)
    }

    /**
     * Represents a content state of the UI, where a list of eclipses is available.
     *
     * @property eclipses The list of eclipse UI items to be displayed.
     * @property errorState The current error state associated with the content state.
     */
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
