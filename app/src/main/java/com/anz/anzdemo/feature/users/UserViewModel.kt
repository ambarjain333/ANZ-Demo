package com.anz.anzdemo.feature.users

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anz.anzdemo.domain.GetUsersUseCase
import com.anz.anzdemo.domain.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class UserViewModel(private val getUsersUseCase: GetUsersUseCase) : ViewModel() {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            getUsersUseCase()
                .catch { e ->
                    Log.e("UserViewModel", "Error fetching users", e)
                    _isLoading.value = false
                }
                .collect {
                    Log.d("UserViewModel", "Users fetched: ${it.size}")
                    _users.value = it
                    _isLoading.value = false
                }
        }
    }
}
