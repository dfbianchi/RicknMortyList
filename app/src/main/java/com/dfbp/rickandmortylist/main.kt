package com.dfbp.rickandmortylist

import kotlinx.coroutines.runBlocking


/* Prueba principal Revision en consola si se esta extrayendo los personajes
    Crea una copia de la lista para poder modificarla
    ya que en la API la lista es solo lectura
*/
fun main(): kotlin.Unit = runBlocking {
    val repo = CharactersRepo
    repo.fetchAndStoreCharacters()

    println("All characters:")
    repo.getAllCharacters().forEach { println("${it.id}: ${it.name} - ${it.status}") }

    val fakeCharacter = Character(
        id = 999, // ID alta para evitar conflictos
        name = "Fake Character",
        status = "Alive",
        species = "Alien",
        type = "",
        gender = "Unknown",
        origin = Origin("Fake Planet", ""),
        location = Location("Fake Location", ""),
        image = "",
        episode = emptyList(),
        url = "",
        created = "2023-01-01T00:00:00.000Z"
    )
    repo.createCharacter(fakeCharacter)

    // Update: Modify the fake character
    val updatedFake = fakeCharacter.copy(name = "Updated Fake Character")
    repo.updateCharacter(999, updatedFake)

    // Delete: Remove the fake character
    repo.deleteCharacter(999)

    // Read again to confirm changes
    println("Characters after operations:")
    repo.getAllCharacters().forEach { println("${it.id}: ${it.name}") }
}
