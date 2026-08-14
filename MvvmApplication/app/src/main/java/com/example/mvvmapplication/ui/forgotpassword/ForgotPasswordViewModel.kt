package com.example.mvvmapplication.ui.forgotpassword

import com.example.mvvmapplication.ui.forgotpassword.model.ForgotPasswordRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmapplication.data.repo.Repo
import com.example.mvvmapplication.ui.forgotpassword.model.ForgotpasswordApiResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ForgotPasswordViewModel
    @Inject constructor (private val repo: Repo) : ViewModel() {


    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()


    private val _message = MutableStateFlow("")
    val message = _message.asStateFlow()
    private val _isSuccess= MutableStateFlow(false)
    val isSuccess=_isSuccess.asStateFlow()

    val forgotPasswordResponse =  MutableStateFlow(ForgotpasswordApiResponse())

    fun onEmailChanged(value: String) {

        _email.value = value
    }


    fun forgotPassword() {

        if (_email.value.isBlank()) {

            _message.value = "Please enter your email"
            return
        }
_isSuccess.value=false

        val request = ForgotPasswordRequest(
            email = _email.value
        )


        val headers = HashMap<String, String>()

        headers["Authorization"] =
            "2|xT8kLp3R9vN6qW1bC4yF7mD0sZ5aH8J2uK6Q3L9P1R"


        viewModelScope.launch {

            try {

                val response = repo.forgotPassword(
                    request=request,
                    header = headers
                )


                if (response.isSuccessful) {

                    _message.value =
                        "Verification request sent successfully"
                    _isSuccess.value=true

                } else {

                    _message.value =
                        "Request failed: ${response.code()}"
                    _isSuccess.value=false
                }

            } catch (e: Exception) {

                _message.value =
                    e.message ?: "Something went wrong"
                _isSuccess.value=false
            }
        }
    }


    fun clearMessage() {

        _message.value = ""
    }
    fun clearSucess(){
        _isSuccess.value=false
    }
}