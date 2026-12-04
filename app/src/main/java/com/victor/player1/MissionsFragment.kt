package com.victor.player1

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.victor.player1.databinding.FragmentMissionsBinding

class MissionsFragment : BindingFragment<FragmentMissionsBinding>(
    FragmentMissionsBinding::inflate
) {

    private lateinit var adapter: MisionAdapter
    private val viewModel: MissionsViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.inicialitzarMissions(
            MisionsDataSource.obtenirMissions(requireContext())
        )

        configurarRecyclerView()

        viewModel.misions.observe(viewLifecycleOwner) { misions ->
            adapter.notifyDataSetChanged()
        }
    }

    private fun configurarRecyclerView() {
        binding.rvMissions.layoutManager =
            LinearLayoutManager(requireContext())

        adapter = MisionAdapter(
            misions = viewModel.misions.value ?: mutableListOf(),

            onEdit = { mision ->
                val fragment = NewMisionFragment().apply {
                    arguments = Bundle().apply {
                        putInt("mision_id", mision.id)
                    }
                }

                navigateTo(fragment)
            },

            onDelete = { mision ->
                viewModel.eliminarMision(mision.id)

                Toast.makeText(
                    requireContext(),
                    getString(R.string.missio_eliminar) + ": " + mision.titol,
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) { mision ->
            Log.d("MissionsFragment", "Missió: ${mision.titol}")
        }

        binding.rvMissions.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        (activity as? MainActivity)?.mostrarMenu(true)
        (activity as? MainActivity)?.seleccionarPestanya(R.id.nav_missions)
    }
}
