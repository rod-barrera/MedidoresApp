package com.example.medidoresapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mediciones")
data class MedicionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val medidorId: String,
    val tipo: String,
    val valor: Double,
    val fecha: String
)