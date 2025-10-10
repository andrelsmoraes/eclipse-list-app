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

@HiltViewModel
class EclipseListViewModel @Inject constructor(
    private val listAllEclipsesUseCase: ListAllEclipsesUseCase,
    private val eclipseUiMapper: EclipseUiMapper
) : ViewModel() {

    private val mutableUiState = MutableStateFlow<EclipseListUiState>(
        value = EclipseListUiState.Loading
    )
    val uiState: StateFlow<EclipseListUiState> = mutableUiState.asStateFlow()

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

    fun onDismissError() {
        mutableUiState.update { currentState ->
            currentState.copyErrorState(errorState = ErrorState.None)
        }
    }

    private fun getGenericErrorState() = when(val currentState = mutableUiState.value) {
        is EclipseListUiState.Loading -> EclipseListUiState.Empty(errorState = ErrorState.Generic)
        else -> currentState.copyErrorState(errorState = ErrorState.Generic)
    }
}
