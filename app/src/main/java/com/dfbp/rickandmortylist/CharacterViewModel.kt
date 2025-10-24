package com.dfbp.rickandmortylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {
    private val repository = CharactersRepo
    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters

    init {
        fetchCharacters()
    }

    private fun fetchCharacters() {
        viewModelScope.launch {
            repository.fetchAndStoreCharacters()
            _characters.value = repository.getAllCharacters()
        }
    }

    fun createCharacter(character: Character) {
        repository.createCharacter(character)
        _characters.value = repository.getAllCharacters()
    }

    fun updateCharacter(id: Int, character: Character) {
        repository.updateCharacter(id, character)
        _characters.value = repository.getAllCharacters()
    }

    fun deleteCharacter(id: Int) {
        repository.deleteCharacter(id)
        _characters.value = repository.getAllCharacters()
    }
}