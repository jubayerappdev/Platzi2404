package com.creativeitinstitute.platziecom2404.data.repository

import com.creativeitinstitute.platziecom2404.data.models.login.RequestLogin
import com.creativeitinstitute.platziecom2404.data.models.login.ResponseLogin
import com.creativeitinstitute.platziecom2404.data.service.AuthService
import retrofit2.Response

import javax.inject.Inject

class AuthRepository @Inject constructor( private val service: AuthService){

    suspend fun login(requestLogin: RequestLogin): Response<ResponseLogin>{

        return service.login(requestLogin)
    }
}