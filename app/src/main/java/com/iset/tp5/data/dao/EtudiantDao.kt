package com.iset.tp5.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.iset.tp5.data.model.Etudiant

@Dao
interface EtudiantDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(etudiant: Etudiant)

    @Delete
    suspend fun delete(etudiant: Etudiant)

    @Update
    suspend fun updateEtudiant(etudiant: Etudiant)

    @Query("SELECT * FROM etudiant_table ORDER BY id ASC")
    fun getAllEtudiants(): LiveData<List<Etudiant>>

    @Query("DELETE FROM etudiant_table")
    suspend fun deleteAll()

    @Query("SELECT * FROM etudiant_table WHERE classe LIKE :query")
    fun searchEtudiantsByClasse(query: String): LiveData<List<Etudiant>>

    @Query("SELECT * FROM etudiant_table WHERE id = :id")
    suspend fun getEtudiantById(id: Int): Etudiant?

    @Query("SELECT * FROM etudiant_table WHERE email = :email")
    suspend fun getEtudiantByEmail(email: String): Etudiant?

    @Query("SELECT COUNT(*) FROM etudiant_table")
    suspend fun getCount(): Int

    @Query("SELECT * FROM etudiant_table WHERE classe = :classe ORDER BY id ASC")
    fun getEtudiantsByClasse(classe: String): LiveData<List<Etudiant>>
}