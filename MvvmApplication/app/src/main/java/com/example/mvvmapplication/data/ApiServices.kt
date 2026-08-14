package com.example.mvvmapplication.data

import com.example.mvvmapplication.ui.forgotpassword.model.ForgotPasswordRequest
import com.example.mvvmapplication.ui.login.model.LoginApiReponse
import com.example.mvvmapplication.ui.login.model.LoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.HeaderMap
import retrofit2.http.POST

interface ApiServices {

@POST("login")
suspend fun login(
    @HeaderMap header : HashMap<String, String>,
    @Body request: LoginRequest
): LoginApiReponse

@POST("forgot-password")
suspend fun forgotpassword
            (
    @HeaderMap header :HashMap<String,String>,
    @Body request: ForgotPasswordRequest
    ): Response<Any>
}