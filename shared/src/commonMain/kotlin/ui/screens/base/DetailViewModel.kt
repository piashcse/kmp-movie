package ui.screens.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import utils.network.UiState

/**
 * Shared state machine for detail screens: loads an item by id, skips reloading the same id,
 * and resets state when navigating to a different item.
 */
abstract class DetailViewModel<ID, T, S>(
    private val initialState: S,
    private val fetch: (ID) -> Flow<UiState<T>>,
    private val isLoaded: (S) -> Boolean,
    private val loadingState: (S) -> S,
    private val errorState: (S, String?) -> S,
    private val successState: (S, T) -> S,
) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<S> = _uiState.asStateFlow()

    private var fetchJob: Job? = null
    private var currentId: ID? = null

    protected fun load(id: ID) {
        if (currentId == id && isLoaded(_uiState.value)) return

        currentId = id
        fetchJob?.cancel()
        _uiState.value = initialState
        fetchJob = viewModelScope.launch {
            fetch(id).collect { result ->
                _uiState.update { state ->
                    when (result) {
                        is UiState.Loading -> loadingState(state)
                        is UiState.Success -> successState(state, result.data)
                        is UiState.Error -> errorState(state, result.exception.message)
                    }
                }
            }
        }
    }
}
