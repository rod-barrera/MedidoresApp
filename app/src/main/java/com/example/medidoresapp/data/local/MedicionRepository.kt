package com.example.medidoresapp.data.local

import com.example.medidoresapp.domain.model.Medicion
import com.example.medidoresapp.domain.model.toDomain
import com.example.medidoresapp.domain.model.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MedicionRepository(
    private val dao: MedicionDao
) {

    val mediciones: Flow<List<Medicion>> =
        dao.getMediciones().map { entities ->
            entities.map { it.toDomain() }
        }

    suspend fun insertarMedicion(medicion: Medicion) {
        dao.insertMedicion(medicion.toEntity())
    }

    suspend fun insertarMedicion(
        medidorId: String,
        tipo: String,
        valor: Double,
        fecha: String
    ) {
        val medicion = Medicion(
            medidorId = medidorId,
            tipo = tipo,
            valor = valor,
            fecha = fecha
        )
        insertarMedicion(medicion)
    }
}