package com.rafael.proffy.model
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit

class AuthRepository(retrofit: Retrofit) {

    private val api = retrofit.create(AuthApi::class.java)

    fun login(request: LoginRequest, callback: (Result<LoginResponse>) -> Unit) {
        api.login("mobile", request)
            .enqueue(object : Callback<LoginResponse> {
                override fun onResponse(
                    call: Call<LoginResponse>,
                    response: Response<LoginResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        callback(Result.success(response.body()!!))
                    } else {
                        callback(Result.failure(Exception("Credenciais inválidas")))
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    callback(Result.failure(t))
                }
            })
    }
}