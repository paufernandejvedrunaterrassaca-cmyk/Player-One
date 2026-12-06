package com.victor.player1

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.victor.player1.databinding.FragmentCreateMisionsBinding
import androidx.fragment.app.activityViewModels

class CreateMisionsFragment : BindingFragment<FragmentCreateMisionsBinding>(
    FragmentCreateMisionsBinding::inflate
) {

    private lateinit var adapter: MisionAdapter
    private val viewModel: MissionsViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        configurarRecyclerView()
        configurarBotons()
    }

    private fun configurarRecyclerView() {

        viewModel.inicialitzarMissions(
            MisionsDataSource.obtenirMissions(requireContext())
        )

        adapter = MisionAdapter(
            misions = viewModel.misions.value ?: mutableListOf(),
            mostrarNomésCreades = true,

            onEdit = { mision ->
                val fragment = NewMisionFragment().apply {
                    arguments = Bundle().apply {
                        putInt("mision_id", mision.id)
                    }
                }
                navigateTo(fragment)
            },

            onDelete = { mision ->
                viewModel.eliminarMision(mision)

                    Toast.makeText(
                        requireContext(),
                        getString(R.string.missio_eliminar) + ": " + mision.titol,
                        Toast.LENGTH_SHORT
                    ).show()
                }
        ) { }

        binding.rvMissionsCreades.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvMissionsCreades.adapter = adapter

        viewModel.misions.observe(viewLifecycleOwner) {
            adapter.notifyDataSetChanged()
        }
    }

    private fun configurarBotons() {
        binding.btnCreateMission.setOnClickListener {
            navigateTo(NewMisionFragment())
        }
    }

    override fun onResume() {
        super.onResume()
        (activity as? MainActivity)?.mostrarMenu(true)
        (activity as? MainActivity)?.seleccionarPestanya(R.id.nav_create)
    }
}
