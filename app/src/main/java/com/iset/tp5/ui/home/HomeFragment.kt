package com.iset.tp5.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import com.iset.tp5.EtudiantApplication
import com.iset.tp5.databinding.FragmentHomeBinding
import com.iset.tp5.viewModel.EtudiantViewModel
import com.iset.tp5.viewModel.EtudiantViewModelFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        val app = requireActivity().application as EtudiantApplication
        EtudiantViewModelFactory(app.repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStats()
    }

    private fun setupStats() {
        // Observer le nombre d'étudiants
        etudiantViewModel.allEtudiants.observe(viewLifecycleOwner) { etudiants ->
            etudiants?.let {
                binding.textTotalEtudiants.text = it.size.toString()

                // Statistiques par classe
                val statsParClasse = it.groupBy { etudiant -> etudiant.classe }
                    .mapValues { it.value.size }

                updateStatsUI(statsParClasse)
            }
        }
    }

    private fun updateStatsUI(statsParClasse: Map<String, Int>) {
        val statsText = if (statsParClasse.isEmpty()) {
            "Aucun étudiant enregistré"
        } else {
            val statsList = statsParClasse.entries.joinToString("\n") { (classe, count) ->
                "• $classe : $count étudiant(s)"
            }
            "Répartition par classe :\n$statsList"
        }

        binding.textStatsClasses.text = statsText
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}