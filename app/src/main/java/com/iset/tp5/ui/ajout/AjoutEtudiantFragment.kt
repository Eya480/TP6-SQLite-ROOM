package com.iset.tp5.ui.ajout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.iset.tp5.EtudiantApplication
import com.iset.tp5.databinding.FragmentAjoutEtudiantBinding
import com.iset.tp5.data.model.Etudiant
import com.iset.tp5.viewModel.EtudiantViewModel
import com.iset.tp5.viewModel.EtudiantViewModelFactory

class AjoutEtudiantFragment : Fragment() {

    private var _binding: FragmentAjoutEtudiantBinding? = null
    private val binding get() = _binding!!

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        val app = requireActivity().application as EtudiantApplication
        EtudiantViewModelFactory(app.repository)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAjoutEtudiantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            val email = binding.inputEmail.text.toString().trim()
            val classe = binding.inputClasse.text.toString().trim()

            if (email.isEmpty() || classe.isEmpty()) {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nouvelEtudiant = Etudiant(email = email, classe = classe)
            etudiantViewModel.insertEtudiant(nouvelEtudiant)

            Toast.makeText(requireContext(), "Étudiant ajouté avec succès", Toast.LENGTH_SHORT).show()

            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
