package com.victor.player1

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.victor.player1.databinding.FragmentMissionsBinding
import androidx.core.content.ContextCompat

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

        binding.ivTemporaryMissions.setOnClickListener {
            viewModel.seleccionarDurada(DuradaMision.TEMPORAL)
        }

        binding.ivPermanentMissions.setOnClickListener {
            viewModel.seleccionarDurada(DuradaMision.PERMANENT)
        }

        binding.tabAllMissions.setOnClickListener {
            viewModel.seleccionarFrequencia(null)
        }

        binding.tabDailyMissions.setOnClickListener {
            viewModel.seleccionarFrequencia(FrequenciaMision.DIARIA)
        }

        binding.tabWeeklyMissions.setOnClickListener {
            viewModel.seleccionarFrequencia(FrequenciaMision.SETMANAL)
        }

        binding.tabMonthlyMissions.setOnClickListener {
            viewModel.seleccionarFrequencia(FrequenciaMision.MENSUAL)
        }

        viewModel.misionsFiltrades.observe(viewLifecycleOwner) { misions ->
            adapter.updateList(misions)
        }

        viewModel.duradaSeleccionada.observe(viewLifecycleOwner) {
            actualizarSeleccion()
        }

        viewModel.frequenciaSeleccionada.observe(viewLifecycleOwner) {
            actualizarSeleccion()
        }
    }

    private fun actualizarSeleccion() {

        val dorado = ContextCompat.getColor(requireContext(), R.color.gold)
        val gris = ContextCompat.getColor(requireContext(), R.color.grey_blue)

        val durada = viewModel.duradaSeleccionada.value
        val frequencia = viewModel.frequenciaSeleccionada.value

        binding.ivTemporaryMissions.setColorFilter(
            if (durada == DuradaMision.TEMPORAL) dorado else gris
        )

        binding.ivPermanentMissions.setColorFilter(
            if (durada == DuradaMision.PERMANENT) dorado else gris
        )

        binding.layoutMissionFrequencyFilters.visibility =
            if (durada == DuradaMision.TEMPORAL) View.VISIBLE else View.GONE

        binding.tabAllMissions.setTextColor(
            if (frequencia == null) dorado else gris
        )

        binding.tabDailyMissions.setTextColor(
            if (frequencia == FrequenciaMision.DIARIA) dorado else gris
        )

        binding.tabWeeklyMissions.setTextColor(
            if (frequencia == FrequenciaMision.SETMANAL) dorado else gris
        )

        binding.tabMonthlyMissions.setTextColor(
            if (frequencia == FrequenciaMision.MENSUAL) dorado else gris
        )

        binding.indicatorAllMissions.visibility =
            if (frequencia == null) View.VISIBLE else View.GONE

        binding.indicatorDailyMissions.visibility =
            if (frequencia == FrequenciaMision.DIARIA) View.VISIBLE else View.GONE

        binding.indicatorWeeklyMissions.visibility =
            if (frequencia == FrequenciaMision.SETMANAL) View.VISIBLE else View.GONE

        binding.indicatorMonthlyMissions.visibility =
            if (frequencia == FrequenciaMision.MENSUAL) View.VISIBLE else View.GONE
    }

    private fun configurarRecyclerView() {
        binding.rvMissions.layoutManager =
            LinearLayoutManager(requireContext())

        adapter = MisionAdapter(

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

        binding.rvMissions.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        (activity as? MainActivity)?.mostrarMenu(true)
        (activity as? MainActivity)?.seleccionarPestanya(R.id.nav_missions)
    }
}
