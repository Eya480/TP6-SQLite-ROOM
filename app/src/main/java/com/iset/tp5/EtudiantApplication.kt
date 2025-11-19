package com.iset.tp5

import android.app.Application
import com.iset.tp5.data.database.EtudiantDatabase
import com.iset.tp5.data.repository.EtudiantRepository
import kotlin.getValue

class EtudiantApplication : Application() {

    val database by lazy { EtudiantDatabase.getDatabase(this) }
    val repository by lazy { EtudiantRepository(database.etudiantDao()) }
}