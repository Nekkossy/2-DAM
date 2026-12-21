package com.example.segundavezconyeicof.domain.useCases

import com.example.primeraapp.data.commons.NetworkResult
import com.example.segundavezconyeicof.data.repositories.RMRepository
import com.example.segundavezconyeicof.domain.model.RMCharacter
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(
    private val rmRepository: RMRepository
) {
    suspend operator fun invoke(id: Int): NetworkResult<RMCharacter> {
        return rmRepository.getCharacterById(id)
    }
}