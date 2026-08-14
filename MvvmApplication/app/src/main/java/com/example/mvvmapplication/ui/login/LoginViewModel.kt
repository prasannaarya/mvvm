package com.example.mvvmapplication.ui.login


import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmapplication.data.repo.Repo
import com.example.mvvmapplication.ui.login.model.DeviceDetails
import com.example.mvvmapplication.ui.login.model.LoginApiReponse
import com.example.mvvmapplication.ui.login.model.LoginRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(val repos: Repo) : ViewModel() {
    var email = MutableStateFlow("")
    var password = MutableStateFlow("")
    private val _errorMsg = MutableStateFlow("")

    val loginRepose = MutableStateFlow<LoginApiReponse>(LoginApiReponse())
    val errorMsg = _errorMsg.asStateFlow()


    fun onEmailChanged(value: String) {
        email.value = value

    }

    fun onPasswordChanged(value: String) {
        password.value = value

    }

    fun login() {

        val emailValue = email.value ?: ""
        val passwordValue = password.value ?: ""

        if (emailValue.isEmpty()) {
            _errorMsg.value = "Please enter email"
        } else if (passwordValue.isEmpty()) {
            _errorMsg.value = "Please enter password"
        } else if (
            !Patterns.EMAIL_ADDRESS.matcher(emailValue).matches()
        ) {
            _errorMsg.value = "enter valid email address "
        } else if (
            passwordValue.length <= 8
        ) {
            _errorMsg.value = " password must have minimum 8 characters "
        } else {
            loginApi()
        }


    }

    private fun loginApi() {
        viewModelScope.launch {
            try {
                val header = HashMap<String, String>()
                header.put("Authorization", "2|xT8kLp3R9vN6qW1bC4yF7mD0sZ5aH8J2uK6Q3L9P1R")
                val request = LoginRequest(
                    email = email.value,
                    password.value,
                    platform = 2,
                    device_id = "1324535737",
                    device_details = DeviceDetails("redmi")
                )
                val response = repos.loginApi(request, header)
                if (response.status == "success") {
                    loginRepose.value = response
                    _errorMsg.value = response.message.toString()

                } else {
                    _errorMsg.value = response.message.toString()
                }
            } catch (e: Exception) {
                _errorMsg.value = e.message ?: "something went wrong"
            }

        }
    }


    fun clearError() {
        _errorMsg.value = ""
    }


}


