package com.creativeitinstitute.platziecom2404.data.service

import com.creativeitinstitute.platziecom2404.data.models.login.RequestLogin
import com.creativeitinstitute.platziecom2404.data.models.login.ResponseLogin
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {

    @POST("auth/login")
    suspend fun login(@Body requestLogin: RequestLogin): Response<ResponseLogin>
}