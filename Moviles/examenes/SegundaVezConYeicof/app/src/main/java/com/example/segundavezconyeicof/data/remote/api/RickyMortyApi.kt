package com.example.segundavezconyeicof.data.remote.api

import com.example.segundavezconyeicof.domain.model.RMCharacter
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface RickyMortyApi {

    @GET(value = "character") //traer cosas
    suspend fun getAllCharacters(): List<RMCharacter>

    @GET(value = "character/{id}")
    suspend fun getCharacterById(@Path("id")id : Int): RMCharacter

    //@POST
    //Añadir cosas

    //@PUT
    //Actualizar cosas

    //@DELETE
    //Eliminar cosas
}