package com.iset.tp5.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iset.tp5.data.repository.EtudiantRepository
import com.iset.tp5.data.model.Etudiant
import kotlinx.coroutines.launch

class EtudiantViewModel(private val repository: EtudiantRepository) : ViewModel() {

    fun insertEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.insert(etudiant)
    }

    val allEtudiants: LiveData<List<Etudiant>> = repository.allEtudiants
    private val _searchResults = MutableLiveData<List<Etudiant>>()
    val searchResults: LiveData<List<Etudiant>> get() = _searchResults


    fun updateEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.update(etudiant)
    }

    fun deleteEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.delete(etudiant)
    }

    fun searchEtudiants(query: String) {
        viewModelScope.launch {
            if (query.isNotEmpty()) {
                    repository.searchEtudiantsByClasse(query).observeForever { results ->
                    _searchResults.postValue(results)
                }
            } else {
                _searchResults.postValue(allEtudiants.value ?: emptyList())
            }
        }
    }

    suspend fun getEtudiantById(id: Int): Etudiant? {
        return repository.getEtudiantById(id)
    }

    suspend fun getEtudiantByEmail(email: String): Etudiant? {
        return repository.getEtudiantByEmail(email)
    }

    suspend fun getCount(): Int {
        return repository.getCount()
    }

    fun deleteAllEtudiants() = viewModelScope.launch {
        repository.deleteAll()
    }
}