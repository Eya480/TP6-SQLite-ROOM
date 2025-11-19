package com.iset.tp5.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "etudiant_table")
data class Etudiant(
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val email: String,
    val classe: String
)
