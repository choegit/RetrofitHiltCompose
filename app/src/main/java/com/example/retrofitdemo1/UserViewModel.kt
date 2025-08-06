package com.example.retrofitdemo1

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val apiService: ApiService
): ViewModel() {

    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

//    init {
//        fetchUsers()  //UserScreen call this
//    }

    fun fetchUsers() {  //TODO: get users from SERVER

        viewModelScope.launch {
            _isLoading.value = true
            try {
//                val userList = RetrofitInstance.api.getUsers()
                val userList = apiService.getUsers()
                _users.value = userList
            } catch (e: Exception) {
                Log.e("UserViewModel", "Error: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }

    }

}