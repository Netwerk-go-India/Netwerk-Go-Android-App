package com.example.core.blueprint

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class OwnerFilter(val label: String) {
    ALL("All"),
    DEV_A("Dev A"),
    DEV_B("Dev B"),
}

data class BlueprintHubUiState(
    val searchQuery: String = "",
    val ownerFilter: OwnerFilter = OwnerFilter.ALL,
    val expandedModules: Set<AppModule> = setOf(AppModule.AUTH, AppModule.LOBBY),
)

class BlueprintHubViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BlueprintHubUiState())
    val uiState: StateFlow<BlueprintHubUiState> = _uiState.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onOwnerFilterSelected(filter: OwnerFilter) {
        _uiState.update { it.copy(ownerFilter = filter) }
    }

    fun onToggleModule(module: AppModule) {
        _uiState.update { state ->
            val updated = if (module in state.expandedModules) {
                state.expandedModules - module
            } else {
                state.expandedModules + module
            }
            state.copy(expandedModules = updated)
        }
    }

    fun filteredScreens(state: BlueprintHubUiState): List<ScreenSpec> {
        val query = state.searchQuery.trim().lowercase()
        return BlueprintCatalog.allScreens.filter { spec ->
            val matchesOwner = when (state.ownerFilter) {
                OwnerFilter.ALL -> true
                OwnerFilter.DEV_A -> spec.owner == DeveloperOwner.DEV_A
                OwnerFilter.DEV_B -> spec.owner == DeveloperOwner.DEV_B
            }
            val matchesQuery = query.isEmpty() ||
                spec.title.lowercase().contains(query) ||
                spec.route.lowercase().contains(query) ||
                spec.module.title.lowercase().contains(query) ||
                spec.number.toString().padStart(2, '0').contains(query)
            matchesOwner && matchesQuery
        }
    }
}
