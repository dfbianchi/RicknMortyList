package com.dfbp.rickandmortylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/*
Operacion CRUD con los personajes de la lista
tambien realiza el manejo de la memoria y los que se muestra en la UI

 */
class CharacterViewModel : ViewModel() {
    private val repository = CharactersRepo
    private val _searchQuery = MutableStateFlow("")
    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters
    val searchQuery: StateFlow<String> = _searchQuery
    val filteredCharacters: StateFlow<List<Character>> = combine(_characters, _searchQuery) { characters, query ->
        if (query.isBlank()) characters else characters.filter { it.name.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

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

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
}