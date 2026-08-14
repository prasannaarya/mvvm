package com.example.mvvmapplication.data.repo


import com.example.mvvmapplication.ui.forgotpassword.model.ForgotPasswordRequest
import com.example.mvvmapplication.data.ApiServices
import com.example.mvvmapplication.ui.login.model.LoginApiReponse
import com.example.mvvmapplication.ui.login.model.LoginRequest
import retrofit2.Response
import javax.inject.Inject

class Repo @Inject constructor(val retrofit: ApiServices) {

    suspend fun loginApi(
        request: LoginRequest, header: HashMap<String, String>): LoginApiReponse {
        return retrofit.login(header, request)
    }

    suspend fun forgotPassword(
        request: ForgotPasswordRequest,
        header: HashMap<String, String>
    ): Response<Any> {
        return retrofit.forgotpassword(header, request)
    }


}