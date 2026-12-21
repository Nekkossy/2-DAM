package com.example.segundavezconyeicof.data.repositories

import android.util.Log
import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.commons.ErrorHandler
import com.example.primeraapp.data.commons.NetworkResult
import com.example.segundavezconyeicof.data.remote.api.RickyMortyApi
import com.example.segundavezconyeicof.domain.model.RMCharacter
import retrofit2.HttpException
import javax.inject.Inject

class RMRepository @Inject constructor(
    private val rickyMortyApi: RickyMortyApi
) {
    suspend fun getCharacters(): NetworkResult<List<RMCharacter>> {
        return try {
            val response = rickyMortyApi.getAllCharacters()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(
                "Ricky Morty Repository",
                String.format("HTTP error: %d - %s", e.code(), e.message())
            )
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d("Ricky Morty Repository", String.format("HTTP error: %s", e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun getCharacterById(id: Int): NetworkResult<RMCharacter> {
        return try {
            val response = rickyMortyApi.getCharacterById(id)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(
                "Ricky Morty Repository",
                String.format("HTTP error: %d - %s", e.code(), e.message())
            )
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d("Ricky Morty Repository", String.format("HTTP error: %s", e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }


}