package com.ilya.todoapp.ui.notes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

import androidx.navigation.NavController
import com.ilya.todoapp.R
import com.ilya.todoapp.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(
    navController: NavController,
    viewModel: NotesViewModel = koinViewModel()
) {
    val notes by viewModel.notes.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.notes),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.showAddNoteDialog() }
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_note))
            }
        }
    ) { paddingValues ->
        if (notes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_notes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(notes, key = { it.id }) { note ->
                    NoteItem(
                        note = note,
                        onClick = { navController.navigate(Screen.NoteDetail.createRoute(note.id)) },
                        onDelete = { viewModel.deleteNote(note) }
                    )
                }
            }
        }
    }

    val addSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    LaunchedEffect(uiState.showAddDialog) {
        if (uiState.showAddDialog) {
            addSheetState.show()
        }
    }

    if (uiState.showAddDialog) {
        AddNoteBottomSheet(
            sheetState = addSheetState,
            onDismiss = { viewModel.hideAddNoteDialog() },
            onConfirm = { title, content ->
                viewModel.addNote(title, content)
                viewModel.hideAddNoteDialog()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteItem(
    note: com.ilya.todoapp.data.model.Note,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )

                if (note.content.stripBasicMarkdown().isNotBlank()) {
                    Text(
                        text = note.content.stripBasicMarkdown(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        modifier = Modifier.padding(top = 4.dp),
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                }


            }
        }
    }
}
fun String.stripBasicMarkdown(): String = this
    // 1) Удалить fenced code blocks ``````
    .replace(Regex("``````"), "")
    // 2) Удалить inline code `...`
    .replace(Regex("`[^`]*`"), "")
    // 3) Превратить ссылки [text](url) -> text
    .replace(Regex("\\[([^\\]]+)]\\(([^)]+)\\)"), "$1")
    // 4) Убрать маркеры ** **, __ __, * *, _ _, ~~ ~~
    .replace(Regex("(\\*\\*|__)(.*?)\\1"), "$2")
    .replace(Regex("(\\*|_)(.*?)\\1"), "$2")
    .replace(Regex("~~(.*?)~~"), "$1")
    // 5) Убрать заголовки/цитаты в начале строк (минимально)
    .replace(Regex("(?m)^\\s{0,3}(#{1,6}\\s+|>\\s+)"), "")
    .replace("\n", " ")

