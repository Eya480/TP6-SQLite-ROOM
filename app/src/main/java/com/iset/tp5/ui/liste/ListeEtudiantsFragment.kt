package com.iset.tp5.ui.liste

import android.app.AlertDialog
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.iset.tp5.EtudiantApplication
import com.iset.tp5.R
import com.iset.tp5.databinding.FragmentListeEtudiantsBinding
import com.iset.tp5.data.model.Etudiant
import com.iset.tp5.databinding.DialogEditEtudiantBinding
import com.iset.tp5.viewModel.EtudiantViewModel
import com.iset.tp5.viewModel.EtudiantViewModelFactory

class ListeEtudiantsFragment : Fragment() {

    private var _binding: FragmentListeEtudiantsBinding? = null
    private val binding get() = _binding!!
    private lateinit var searchView: SearchView
    private var isSearching = false
    private var searchMenuItem: MenuItem? = null

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        val app = requireActivity().application as EtudiantApplication
        EtudiantViewModelFactory(app.repository)
    }

    private lateinit var adapter: EtudiantAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListeEtudiantsBinding.inflate(inflater, container, false)
        setupToolbar()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeEtudiants()
        observeSearchResults()
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.main, menu)

        searchMenuItem = menu.findItem(R.id.action_search)
        searchView = searchMenuItem?.actionView as SearchView

        setupSearchView()
        super.onCreateOptionsMenu(menu, inflater)
    }

    private fun setupToolbar() {
        (requireActivity() as? AppCompatActivity)?.let { activity ->
            activity.setSupportActionBar(binding.toolbar)
            activity.supportActionBar?.setDisplayHomeAsUpEnabled(false)
        }
    }

    private fun setupSearchView() {
        searchView.queryHint = "Rechercher par classe ou email..."

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                isSearching = newText?.isNotEmpty() == true
                etudiantViewModel.searchEtudiants(newText ?: "")
                return true
            }
        })

        searchMenuItem?.setOnActionExpandListener(object : MenuItem.OnActionExpandListener {
            override fun onMenuItemActionExpand(item: MenuItem): Boolean {
                return true
            }

            override fun onMenuItemActionCollapse(item: MenuItem): Boolean {
                isSearching = false
                etudiantViewModel.searchEtudiants("")
                binding.textListe.text = "Liste des étudiants"
                return true
            }
        })
    }

    private fun setupRecyclerView() {
        adapter = EtudiantAdapter(emptyList())
        binding.recyclerViewEtudiants.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewEtudiants.adapter = adapter

        // Gestion des clics
        adapter.setOnItemClickListener { etu ->
            val bundle = Bundle().apply {
                putInt("idEtudiant", etu.id)
            }
            findNavController().navigate(R.id.action_liste_to_detail, bundle)
        }

        adapter.setOnItemLongClickListener { etu ->
            showDeleteConfirmationDialog(etu)
            true
        }

        // Gestion du bouton modifier
        adapter.setOnItemUpdateListener { etu ->
            showUpdateDialog(etu)
        }
    }

    private fun observeEtudiants() {
        etudiantViewModel.allEtudiants.observe(viewLifecycleOwner) { etudiants ->
            etudiants?.let {
                if (!isSearching) {
                    adapter.updateList(it)
                    updateEmptyState(it.isEmpty())
                }
            }
        }
    }

    private fun observeSearchResults() {
        etudiantViewModel.searchResults.observe(viewLifecycleOwner) { results ->
            results?.let {
                if (isSearching) {
                    adapter.updateList(it)
                    updateEmptyState(it.isEmpty())

                    if (it.isNotEmpty()) {
                        binding.textListe.text = "Résultats de recherche (${it.size})"
                    } else {
                        binding.textListe.text = "Résultats de recherche"
                    }
                }
            }
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            binding.textEmpty.visibility = View.VISIBLE
            binding.recyclerViewEtudiants.visibility = View.GONE

            if (isSearching) {
                binding.textEmpty.text = "Aucun étudiant trouvé pour cette recherche"
            } else {
                binding.textEmpty.text = "Aucun étudiant enregistré"
            }
        } else {
            binding.textEmpty.visibility = View.GONE
            binding.recyclerViewEtudiants.visibility = View.VISIBLE
        }
    }

    private fun showDeleteConfirmationDialog(etudiant: Etudiant) {
        AlertDialog.Builder(requireContext())
            .setTitle("Supprimer étudiant")
            .setMessage("Voulez-vous vraiment supprimer ${etudiant.email} ?")
            .setPositiveButton("Oui") { _, _ ->
                etudiantViewModel.deleteEtudiant(etudiant)
                Toast.makeText(requireContext(), "Étudiant supprimé ✅", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Annuler", null)
            .show()
    }

    private fun showUpdateDialog(etudiant: Etudiant) {
        val dialogBinding = DialogEditEtudiantBinding.inflate(LayoutInflater.from(requireContext()))

        dialogBinding.editEmail.setText(etudiant.email)
        dialogBinding.editClasse.setText(etudiant.classe)
        dialogBinding.textTitle.text = "Modifier l'étudiant"

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogBinding.root)
            .setPositiveButton("SAUVEGARDER") { dialogInterface, _ ->
                val newEmail = dialogBinding.editEmail.text.toString().trim()
                val newClasse = dialogBinding.editClasse.text.toString().trim()

                if (newEmail.isNotEmpty() && newClasse.isNotEmpty()) {
                    val updatedEtudiant = etudiant.copy(
                        email = newEmail,
                        classe = newClasse
                    )
                    etudiantViewModel.updateEtudiant(updatedEtudiant)
                    Toast.makeText(requireContext(), "Étudiant modifié ✅", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                }
                dialogInterface.dismiss()
            }
            .setNegativeButton("ANNULER") { dialogInterface, _ ->
                dialogInterface.dismiss()
            }
            .create()

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}