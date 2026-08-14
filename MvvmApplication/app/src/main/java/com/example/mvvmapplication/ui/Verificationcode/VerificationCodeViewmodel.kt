package com.example.mvvmapplication.ui.Verificationcode

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmapplication.data.repo.Repo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class VerificationCodeViewModel @Inject constructor(
    private val repo: Repo
) : ViewModel() {
    private val _verificationCode=MutableStateFlow("")
    val verificationCode=_verificationCode.asStateFlow()
    private val _message=MutableStateFlow("")
    val message=_message.asStateFlow()
    private val _isLoading=MutableStateFlow(false)
    val isloading=_isLoading.asStateFlow()
    fun onVerificationCodeChange(value:String){
        if (value.all { it.isDigit() }){
            _verificationCode.value=value
        }
    }
    fun verifyCode(){
        if (_verificationCode.value.isBlank()){
            _message.value="Please Enter Verification Code"
            return
        }
        if (_verificationCode.value.length !=6){
            _message.value="Please Enter a Valid 6-digit Code"
            return
        }
        viewModelScope.launch {
            try {
                _isLoading.value=true
            }catch (e: Exception){
                _message.value=
                    e.message?:"Something Went Wrong"
            }
            finally {
                _isLoading.value=false
            }
        }
    }
    fun clearMessage(){
        _message.value=""
    }
}
