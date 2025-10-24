package com.dfbp.rickandmortylist

/*
Se Crea un Objeto CharactersRepo para extraer cada personaje dede la lista
Para poder guardarlo en la memoria y poder modificarlo
 */
object CharactersRepo {
    private val characters = mutableListOf<Character>()

//Funcion para guardar memoria
    suspend fun fetchAndStoreCharacters(page: Int = 1) {
        try {
            val response = ApiClient.api.getCharacters(page)
            characters.addAll(response.results)
            println("Extrayendo ${response.results.size} Personajes.")
        } catch (e: Exception) {
            println("Error extrayendo personaje: ${e.message}")
        }
    }


    fun getAllCharacters(): List<Character> = characters.toList()


    fun createCharacter(character: Character) {
        characters.add(character)
        println("Creando personaje: ${character.name}")
    }


    fun updateCharacter(id: Int, updatedCharacter: Character) {
        val index = characters.indexOfFirst { it.id == id }
        if (index != -1) {
            characters[index] = updatedCharacter
            println("Actualizando personaje: ${updatedCharacter.name}")
        } else {
            println("Personaje con ID $id no encontrado.")
        }
    }


    fun deleteCharacter(id: Int) {
        val removed = characters.removeIf { it.id == id }
        if (removed) {
            println("Borrando personaje con ID $id")
        } else {
            println("Personaje con ID $id no encontrado.")
        }
    }
}