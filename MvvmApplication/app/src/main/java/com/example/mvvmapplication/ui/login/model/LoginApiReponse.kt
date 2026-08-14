package com.example.mvvmapplication.ui.login.model

data class LoginApiReponse(
    val data: Data? = null,
    val message: String? = "",
    val role: String? = "",
    var status: String? = "",
    val token: String? = ""
)

data class Data(
    val address: String? = "",
    val country_id: Int? = 0,
    val country_name: String? = "",
    val email: String? = "",
    val email_verify_status: Int? = 0,
    val gender: Int? = 0,
    val id: String? = "",
    val mobile: String? = "",
    val name: String? = "",
    val phone_code: String? = "",
    val professional: Int? = 0,
    val professional_image: String? = "",
    val profile_picture: String? = "",
    val whatsapp: String? = "",
    val whatsapp_code: String? = ""
)