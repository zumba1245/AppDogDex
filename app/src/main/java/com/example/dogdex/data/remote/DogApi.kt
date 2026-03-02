package com.example.dogdex.data

import com.example.dogdex.data.remote.dto.DogDto
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface DogApi {

    @Headers("x-api-key: live_D78FQUgf7lFOhLclQhYq5y5wSx4GjZwR03WHn94xtVhCWsJyJ1ORujYnQdNStiGp")
    @GET("breeds")
    suspend fun getDogs(
        @Query("limit") limit: Int = 20,
        @Query("page") page: Int = 0
    ): List<DogDto>
}
