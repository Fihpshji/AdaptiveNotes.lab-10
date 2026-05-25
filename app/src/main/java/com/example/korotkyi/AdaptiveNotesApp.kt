package com.example.korotkyi

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Note(val id: Int, val title: String, val text: String)

val sampleNotes = listOf(
    Note(1, "Перша нотатка", "Це приклад нотатки."),
    Note(2, "Завдання", "Купити молоко, зарядити ноутбук."),
    Note(3, "Ідея", "Зробити адаптивний застосунок для лаби.")
)

@Composable
fun AdaptiveNotesApp(widthSizeClass: WindowWidthSizeClass) {
    when (widthSizeClass) {
        WindowWidthSizeClass.Compact -> NotesPhoneLayout()
        else -> NotesTabletLayout()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesPhoneLayout() {
    var selected by remember { mutableStateOf<Note?>(null) }
    if (selected == null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.notes_list)) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { padding ->
            NotesList(
                notes = sampleNotes,
                onClick = { selected = it },
                modifier = Modifier.padding(padding)
            )
        }
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(selected!!.title) },
                    navigationIcon = {
                        IconButton(onClick = { selected = null }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { padding ->
            NoteDetails(
                note = selected!!,
                onBack = { selected = null },
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesTabletLayout() {
    var selected by remember { mutableStateOf(sampleNotes.first()) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Row(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            NotesList(
                notes = sampleNotes,
                onClick = { selected = it },
                modifier = Modifier.weight(1f)
            )
            VerticalDivider()
            NoteDetails(
                note = selected,
                onBack = {},
                modifier = Modifier.weight(2f)
            )
        }
    }
}

@Composable
fun NotesList(
    notes: List<Note>,
    onClick: (Note) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(notes) { note ->
            val desc = stringResource(R.string.note_description, note.title)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = desc }
                    .clickable { onClick(note) },
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = note.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = note.text,
                        maxLines = 1,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun NoteDetails(
    note: Note,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = note.title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(Modifier.height(12.dp))
        Text(
            text = note.text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(name = "Phone", widthDp = 360, heightDp = 640)
@Composable
fun PhonePreview() {
    AdaptiveNotesApp(WindowWidthSizeClass.Compact)
}

@Preview(name = "Tablet", widthDp = 1280, heightDp = 800)
@Composable
fun TabletPreview() {
    AdaptiveNotesApp(WindowWidthSizeClass.Expanded)
}