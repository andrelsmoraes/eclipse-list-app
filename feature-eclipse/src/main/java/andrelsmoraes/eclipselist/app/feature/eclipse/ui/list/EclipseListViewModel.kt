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
import javax.inject.Inject

@HiltViewModel
class EclipseListViewModel @Inject constructor(
    private val listAllEclipsesUseCase: ListAllEclipsesUseCase
) : ViewModel() {

    private val mutableUiState = MutableStateFlow<EclipseListUiState>(
        value = EclipseListUiState.Loading
    )
    val uiState: StateFlow<EclipseListUiState> = mutableUiState.asStateFlow()

    init {
        loadEclipses()
    }

    fun loadEclipses() = viewModelScope.launch {
        val eclipses = listAllEclipsesUseCase()
        mutableUiState.update {
            if (eclipses.isEmpty()) {
                EclipseListUiState.Empty
            } else {
                EclipseListUiState.Success(
                    eclipses = eclipses
                        .map(EclipseUiItem::fromDomain)
                )
            }
        }
    }
}
