package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase.ListAllEclipsesUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * ViewModel for managing the state and logic of the Eclipse List UI.
 *
 * @property listAllEclipsesUseCase Use case for retrieving a list of eclipses.
 * @property eclipseUiMapper Mapper for converting domain eclipse objects to UI models.
 */
@HiltViewModel
class EclipseListViewModel @Inject constructor(
    private val listAllEclipsesUseCase: ListAllEclipsesUseCase,
    private val eclipseUiMapper: EclipseUiMapper
) : ViewModel() {
    //TODO base ViewModel

    private val mutableUiState = MutableStateFlow<EclipseListUiState>(
        value = EclipseListUiState.Loading
    )
    val uiState: StateFlow<EclipseListUiState> = mutableUiState.asStateFlow()

    init {
        onLoadEclipses()
    }

    /**
     * Loads the list of eclipses and updates the UI state accordingly.
     * Handles both successful and error scenarios.
     */
    fun onLoadEclipses() = viewModelScope.launch {
        mutableUiState.update { EclipseListUiState.Loading }

        val state = runCatching {
            val eclipses = listAllEclipsesUseCase()
            if (eclipses.isNotEmpty()) {
                EclipseListUiState.Content(
                    eclipses = eclipses
                        .map(eclipseUiMapper::toUiItem),
                )
            } else {
                EclipseListUiState.Empty()
            }
        }.getOrElse { error ->
            Timber.e(error, "Error loading eclipses")
            getGenericErrorState()
            //TODO handle different error types
        }

        mutableUiState.update { state }
    }

    /**
     * Dismisses the current error state in the UI.
     */
    fun onDismissError() {
        mutableUiState.update { currentState ->
            currentState.copyErrorState(errorState = ErrorState.None)
        }
    }

    /**
     * Returns a generic error state based on the current UI state.
     *
     * @return A new UI state with a generic error.
     */
    private fun getGenericErrorState() = when(val currentState = mutableUiState.value) {
        is EclipseListUiState.Loading -> EclipseListUiState.Empty(errorState = ErrorState.Generic)
        else -> currentState.copyErrorState(errorState = ErrorState.Generic)
    }
}
