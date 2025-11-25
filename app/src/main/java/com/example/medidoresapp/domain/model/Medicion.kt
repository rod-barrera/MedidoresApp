package com.example.medidoresapp.domain.model

import com.example.medidoresapp.data.local.MedicionEntity

data class Medicion(
    val id: Int = 0,
    val medidorId: String,
    val tipo: String,
    val valor: Double,
    val fecha: String
)

fun MedicionEntity.toDomain(): Medicion =
    Medicion(
        id = id,
        medidorId = medidorId,
        tipo = tipo,
        valor = valor,
        fecha = fecha
    )

fun Medicion.toEntity(): MedicionEntity =
    MedicionEntity(
        id = id,
        medidorId = medidorId,
        tipo = tipo,
        valor = valor,
        fecha = fecha
    )