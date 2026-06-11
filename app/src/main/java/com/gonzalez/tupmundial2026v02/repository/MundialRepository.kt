package com.gonzalez.tupmundial2026v02.repository

import com.gonzalez.tupmundial2026v02.models.DTOPartidosDetalle
import com.gonzalez.tupmundial2026v02.models.DTOPartidosLista
import com.gonzalez.tupmundial2026v02.network.MundialApiService

class MundialRepository (private val api: MundialApiService){
    suspend fun fetchPartidosLista(): List<DTOPartidosLista> {
        return api.getPartidosLista()
    }

    suspend fun fetchPartidosDetalle(): DTOPartidosDetalle {
        return api.getPartidosDetalle()[0]
    }

}
