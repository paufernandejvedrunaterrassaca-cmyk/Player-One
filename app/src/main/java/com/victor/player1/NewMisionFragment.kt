package com.victor.player1

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import com.victor.player1.databinding.FragmentNewMisionBinding
import androidx.core.content.ContextCompat

class NewMisionFragment : BindingFragment<FragmentNewMisionBinding>(
    FragmentNewMisionBinding::inflate
) {

    private var misionEditar: Mision? = null
    private var duradaSeleccionada = DuradaMision.TEMPORAL
    private var frequenciaSeleccionada = FrequenciaMision.DIARIA

    private val viewModel: MissionsViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.inicialitzarMissions(
            MisionsDataSource.obtenirMissions(requireContext())
        )

        carregarMisionEditar()
        configurarSelectors()

        binding.btnSaveMission.setOnClickListener {
            guardarMision()
        }
    }

    private fun configurarSelectors() {

        binding.optionTemporary.setOnClickListener {
            duradaSeleccionada = DuradaMision.TEMPORAL
            actualizarSeleccion()
        }

        binding.optionPermanent.setOnClickListener {
            duradaSeleccionada = DuradaMision.PERMANENT
            actualizarSeleccion()
        }

        binding.optionDaily.setOnClickListener {
            frequenciaSeleccionada = FrequenciaMision.DIARIA
            actualizarSeleccion()
        }

        binding.optionWeekly.setOnClickListener {
            frequenciaSeleccionada = FrequenciaMision.SETMANAL
            actualizarSeleccion()
        }

        binding.optionMonthly.setOnClickListener {
            frequenciaSeleccionada = FrequenciaMision.MENSUAL
            actualizarSeleccion()
        }

        actualizarSeleccion()
    }

    private fun actualizarSeleccion() {

        val dorado = ContextCompat.getColor(requireContext(), R.color.gold)
        val gris = ContextCompat.getColor(requireContext(), R.color.grey_blue)

        binding.optionTemporary.setTextColor(
            if (duradaSeleccionada == DuradaMision.TEMPORAL) dorado else gris
        )

        binding.optionPermanent.setTextColor(
            if (duradaSeleccionada == DuradaMision.PERMANENT) dorado else gris
        )

        binding.layoutMissionFrequency.visibility =
            if (duradaSeleccionada == DuradaMision.TEMPORAL) View.VISIBLE else View.GONE

        binding.optionDaily.setTextColor(
            if (frequenciaSeleccionada == FrequenciaMision.DIARIA) dorado else gris
        )

        binding.optionWeekly.setTextColor(
            if (frequenciaSeleccionada == FrequenciaMision.SETMANAL) dorado else gris
        )

        binding.optionMonthly.setTextColor(
            if (frequenciaSeleccionada == FrequenciaMision.MENSUAL) dorado else gris
        )
    }

    private fun carregarMisionEditar() {
        val id = arguments?.getInt("mision_id", -1) ?: -1

        if (id != -1) {
            misionEditar = viewModel.misions.value
                ?.firstOrNull { it.id == id && it.creadaPerUsuari }

            misionEditar?.let { mision ->
                binding.inputMissionName.setText(mision.titol)
                binding.inputMissionDescription.setText(mision.descripcio)
                binding.inputMissionReward.setText(mision.xp.toString())

                duradaSeleccionada = mision.durada
                frequenciaSeleccionada = mision.frequencia ?: FrequenciaMision.DIARIA

                actualizarSeleccion()
            }
        }
    }

    private fun guardarMision() {
        val nom = binding.inputMissionName.text.toString().trim()
        val descripcio = binding.inputMissionDescription.text.toString().trim()
        val recompensa = binding.inputMissionReward.text.toString().trim().toIntOrNull()

        if (nom.isEmpty()) {
            binding.inputMissionName.error = binding.inputMissionName.hint
            return
        }

        if (recompensa == null || recompensa < 0) {
            binding.inputMissionReward.error = binding.inputMissionReward.hint
            return
        }

        if (misionEditar == null) {
            val novaMision = Mision(
                id = 0,
                emoji = "⭐",
                titol = nom,
                descripcio = descripcio,
                progres = 0,
                objectiu = 1,
                xp = recompensa,
                monedes = 0,
                estat = Estat.PENDENT,
                creadaPerUsuari = true,
                durada = duradaSeleccionada,
                frequencia = if (duradaSeleccionada == DuradaMision.TEMPORAL) {
                    frequenciaSeleccionada
                } else {
                    null
                }
            )

            viewModel.afegirMision(novaMision)

        } else {
            val misionActualitzada = misionEditar!!.copy(
                titol = nom,
                descripcio = descripcio,
                xp = recompensa,
                durada = duradaSeleccionada,
                frequencia = if (duradaSeleccionada == DuradaMision.TEMPORAL) {
                    frequenciaSeleccionada
                } else {
                    null
                }
            )

            viewModel.actualitzarMision(misionEditar!!, misionActualitzada)
        }

        Toast.makeText(
            requireContext(),
            getString(R.string.nova_missio_guardar),
            Toast.LENGTH_SHORT
        ).show()

        parentFragmentManager.popBackStack()
    }
}
