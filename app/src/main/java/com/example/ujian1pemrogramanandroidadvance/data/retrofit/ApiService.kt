package com.example.ujian1pemrogramanandroidadvance.data.retrofit

import com.example.ujian1pemrogramanandroidadvance.data.response.DetailEventResponse
import com.example.ujian1pemrogramanandroidadvance.data.response.EventListResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("events")
    fun getEvents(
        @Query("active") active: Int
    ): Call<EventListResponse>

    @GET("events")
    fun getSearchEvent(
        @Query("active") active: Int,
        @Query("q") q: String
    ): Call<EventListResponse>

    @GET("events/{id}")
    fun getDetailEvent(
        @Path("id") id: Int
    ): Call<DetailEventResponse>
}