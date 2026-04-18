package com.example.appophilia

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("api/characters/house/{house}")
    suspend fun getCharacters(
        @Path("house") house: String
    ): List<CharactersItem>

    @GET("api/characters/staff")
    suspend fun getStaff(): List<CharactersItem>

    @GET("api/spells")
    suspend fun getSpells(): List<SpellsDataItem>
}