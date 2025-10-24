package com.dfbp.rickandmortylist

object CharactersRepo {
    private val characters = mutableListOf<Character>()

    // Fetch from API and store in memory
    suspend fun fetchAndStoreCharacters(page: Int = 1) {
        try {
            val response = ApiClient.api.getCharacters(page)
            characters.addAll(response.results)
            println("Fetched ${response.results.size} characters.")
        } catch (e: Exception) {
            println("Error fetching characters: ${e.message}")
        }
    }

    // Read: Get all characters
    fun getAllCharacters(): List<Character> = characters.toList()

    // Create: Add a new character (simulated, e.g., a fake one)
    fun createCharacter(character: Character) {
        characters.add(character)
        println("Created character: ${character.name}")
    }

    // Update: Modify an existing character by ID
    fun updateCharacter(id: Int, updatedCharacter: Character) {
        val index = characters.indexOfFirst { it.id == id }
        if (index != -1) {
            characters[index] = updatedCharacter
            println("Updated character: ${updatedCharacter.name}")
        } else {
            println("Character with ID $id not found.")
        }
    }

    // Delete: Remove a character by ID
    fun deleteCharacter(id: Int) {
        val removed = characters.removeIf { it.id == id }
        if (removed) {
            println("Deleted character with ID $id")
        } else {
            println("Character with ID $id not found.")
        }
    }
}