package com.iset.tp5.data.repository

import androidx.lifecycle.LiveData
import com.iset.tp5.data.dao.EtudiantDao
import com.iset.tp5.data.model.Etudiant

class EtudiantRepository(private val etudiantDao: EtudiantDao) {

    val allEtudiants: LiveData<List<Etudiant>> = etudiantDao.getAllEtudiants()

    suspend fun insert(etudiant: Etudiant) {
        etudiantDao.insert(etudiant)
    }

    suspend fun delete(etudiant: Etudiant) {
        etudiantDao.delete(etudiant)
    }

    suspend fun update(etudiant: Etudiant) {
        etudiantDao.updateEtudiant(etudiant)
    }

    suspend fun deleteAll() {
        etudiantDao.deleteAll()
    }

    suspend fun getEtudiantById(id: Int): Etudiant? {
        return etudiantDao.getEtudiantById(id)
    }

    fun searchEtudiantsByClasse(query: String): LiveData<List<Etudiant>> {
        return etudiantDao.searchEtudiantsByClasse("%$query%")
    }

    suspend fun getEtudiantByEmail(email: String): Etudiant? {
        return etudiantDao.getEtudiantByEmail(email)
    }

    suspend fun getCount(): Int {
        return etudiantDao.getCount()
    }
}