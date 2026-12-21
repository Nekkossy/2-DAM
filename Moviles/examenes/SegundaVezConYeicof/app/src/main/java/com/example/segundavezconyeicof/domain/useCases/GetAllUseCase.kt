package com.example.segundavezconyeicof.domain.useCases

import com.example.primeraapp.data.commons.NetworkResult
import com.example.segundavezconyeicof.data.repositories.RMRepository
import com.example.segundavezconyeicof.domain.model.RMCharacter
import javax.inject.Inject

class GetAllUseCase @Inject constructor(
    //Inyectar repositorio
    private val rmRepository: RMRepository
) {
    //funcion suspend
    suspend operator fun invoke(): NetworkResult<List<RMCharacter>> {
        return rmRepository.getCharacters()
    }
}