package com.ilya.todoapp.ui.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilya.todoapp.data.model.Note
import com.ilya.todoapp.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(private val noteRepository: NoteRepository) : ViewModel() {
    val notes: StateFlow<List<Note>> = noteRepository.getAllNotes()
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _uiState = MutableStateFlow<NotesUiState>(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()
    
    fun addNote(title: String, content: String = "") {
        if (title.isBlank()) return
        
        viewModelScope.launch {
            val currentTime = System.currentTimeMillis()
            noteRepository.insertNote(
                Note(
                    title = title.trim(),
                    content = content.trim(),
                    createdAt = currentTime,
                    updatedAt = currentTime
                )
            )
        }
    }
    
    fun updateNote(note: Note, title: String, content: String) {
        viewModelScope.launch {
            noteRepository.updateNote(
                note.copy(
                    title = title.trim(),
                    content = content.trim(),
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }
    
    fun deleteNote(note: Note) {
        viewModelScope.launch {
            noteRepository.deleteNote(note)
        }
    }
    
    fun showAddNoteDialog() {
        _uiState.value = _uiState.value.copy(showAddDialog = true)
    }
    
    fun hideAddNoteDialog() {
        _uiState.value = _uiState.value.copy(showAddDialog = false)
    }
    
    fun selectNote(note: Note?) {
        _uiState.value = _uiState.value.copy(selectedNote = note)
    }
}

data class NotesUiState(
    val showAddDialog: Boolean = false,
    val selectedNote: Note? = null
)

