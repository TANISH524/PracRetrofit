package com.example.pracretrofit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    // ─── Users ───────────────────────────
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    private val _isLoadingUsers = MutableStateFlow(false)
    val isLoadingUsers: StateFlow<Boolean> = _isLoadingUsers

    private val _errorUsers = MutableStateFlow<String?>(null)
    val errorUsers: StateFlow<String?> = _errorUsers

    // ─── Photos ──────────────────────────
    private val _photos = MutableStateFlow<List<Photo>>(emptyList())
    val photos: StateFlow<List<Photo>> = _photos

    private val _isLoadingPhotos = MutableStateFlow(false)
    val isLoadingPhotos: StateFlow<Boolean> = _isLoadingPhotos

    private val _errorPhotos = MutableStateFlow<String?>(null)
    val errorPhotos: StateFlow<String?> = _errorPhotos

    // ─── Init ────────────────────────────
    init {
        fetchUsers()
        fetchPhotos()
    }

    // ─── Fetch Users ─────────────────────
    fun fetchUsers() {
        viewModelScope.launch {
            _isLoadingUsers.value = true
            _errorUsers.value = null
            try {
                val result = RetrofitInstance.api.getUsers()
                _users.value = result
                android.util.Log.d("RETROFIT", "Users aaye: $result")
            } catch (e: Exception) {
                _errorUsers.value = "Error: ${e.message}"
                android.util.Log.e("RETROFIT", "Users Error: ${e.message}")
            } finally {
                _isLoadingUsers.value = false
            }
        }
    }

    // ─── Fetch Photos ────────────────────
    fun fetchPhotos() {
        viewModelScope.launch {
            _isLoadingPhotos.value = true
            _errorPhotos.value = null
            try {
                val result = RetrofitInstance.api.getPhotos()
                _photos.value = result
                android.util.Log.d("RETROFIT", "Photos aaye: $result")
            } catch (e: Exception) {
                _errorPhotos.value = "Error: ${e.message}"
                android.util.Log.e("RETROFIT", "Photos Error: ${e.message}")
            } finally {
                _isLoadingPhotos.value = false
            }
        }
    }
}
