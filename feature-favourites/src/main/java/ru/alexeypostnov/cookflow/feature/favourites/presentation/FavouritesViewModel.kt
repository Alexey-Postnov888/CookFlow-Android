package ru.alexeypostnov.cookflow.feature.favourites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import ru.alexeypostnov.cookflow.core.domain.usecase.GetFavouriteRecipesUseCase
import ru.alexeypostnov.cookflow.core.ui.mapper.toUi
import ru.alexeypostnov.cookflow.core.ui.model.RecipeUI

class FavouritesViewModel(
    private val getFavouriteRecipesUseCase: GetFavouriteRecipesUseCase
): ViewModel() {
    private val _recipes = MutableStateFlow<List<RecipeUI>>(emptyList())
    val recipes: StateFlow<List<RecipeUI>> get() = _recipes.asStateFlow()

    private val _isLoading = MutableStateFlow<Boolean>(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>("")
    val error: StateFlow<String?> get() = _error.asStateFlow()

    init {
        loadRecipes()
    }

    fun loadRecipes() {
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                getFavouriteRecipesUseCase().collectLatest { recipes ->
                    _recipes.value = recipes.map { it.toUi() }
                    _isLoading.value = false
                    _error.value = null
                }
            } catch (e: Exception) {
                _error.value = "Не удалось загрузить рецепты"
            }
        }
    }
}