package ru.alexeypostnov.cookflow.feature.recipe.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import ru.alexeypostnov.cookflow.core.domain.usecase.GetRecipeByIdUseCase
import ru.alexeypostnov.cookflow.core.ui.mapper.toUi
import ru.alexeypostnov.cookflow.core.ui.model.RecipeUI

class RecipeViewModel(
    private val recipeId: Int,
    private val getRecipeByIdUseCase: GetRecipeByIdUseCase
): ViewModel() {
    private val _recipe = MutableStateFlow<RecipeUI>(RecipeUI.empty())
    val recipe: StateFlow<RecipeUI> get() = _recipe

    private val _isLoading = MutableStateFlow<Boolean>(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>("")
    val error: StateFlow<String?> get() = _error.asStateFlow()

    init {
        loadRecipe()
    }

    private fun loadRecipe() {
        if (_isLoading.value) return

        viewModelScope.launch {
            getRecipeByIdUseCase(recipeId)
                .onStart {
                    _isLoading.value = true
                    _error.value = null
                }
                .catch {
                    _isLoading.value = false
                    _error.value = "Ошибка загрузки рецепта"
                }
                .collect {
                    _isLoading.value = false

                    it?.let {
                        _recipe.value = it.toUi()
                    }
                }
        }
    }
}