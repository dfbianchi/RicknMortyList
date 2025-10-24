package com.dfbp.rickandmortylist

import kotlinx.coroutines.runBlocking

fun main(): kotlin.Unit = runBlocking {
    val repo = CharactersRepo

    // Fetch characters from API
    repo.fetchAndStoreCharacters()

    // Read: Display all characters
    println("All characters:")
    repo.getAllCharacters().forEach { println("${it.id}: ${it.name} - ${it.status}") }

    // Create: Add a fake character
    val fakeCharacter = Character(
        id = 999, // Use a high ID to avoid conflicts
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
