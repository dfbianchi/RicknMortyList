package com.dfbp.rickandmortylist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

/*
Las pantallas de la UI aqui se muestra la lista, se organiza el buscador, y el menu de agregar personaje
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(navController: NavController, viewModel: CharacterViewModel) {
    val characters by viewModel.characters.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Rick and Morty Personajes", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("form/-1") }) { // -1 for new
            Text("Nuevo Personaje")
        }
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            label = { Text("Busqueda por nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(characters) { character ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(character.name, style = MaterialTheme.typography.titleMedium)
                            Text("${character.species} - ${character.status}")
                        }
                        Button(onClick = { navController.navigate("form/${character.id}") }) {
                            Text("Editar")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = { viewModel.deleteCharacter(character.id) }) {
                            Text("Borrar")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterFormScreen(navController: NavController, viewModel: CharacterViewModel, characterId: Int?) {
    var name by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val statusOptions = listOf("Vivo", "Muerto","Desconocido")


    LaunchedEffect(characterId) {
        if (characterId != null && characterId != -1) {
            val character = viewModel.characters.value.find { it.id == characterId }
            character?.let {
                name = it.name
                species = it.species
                status = it.status
                gender = it.gender
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (characterId == -1) "Crear Personaje" else "Editar Personaje", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
        OutlinedTextField(value = species, onValueChange = { species = it }, label = { Text("Especie") })
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = status,
                onValueChange = {},
                label = { Text("Estado") },
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                statusOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            status = option
                            expanded = false
                        }
                    )
                }
            }
        }
        OutlinedTextField(value = gender, onValueChange = { gender = it }, label = { Text("Genero") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val character = Character(
                id = characterId ?: (viewModel.characters.value.maxOfOrNull { it.id } ?: 0) + 1,
                name = name,
                status = status,
                species = species,
                type = "",
                gender = gender,
                origin = Origin("", ""),
                location = Location("", ""),
                image = "",
                episode = emptyList(),
                url = "",
                created = ""
            )
            if (characterId == -1) viewModel.createCharacter(character) else viewModel.updateCharacter(
                characterId!!,
                character)
            navController.popBackStack()
        }) {
            Text("Guardar")
        }
    }
}
