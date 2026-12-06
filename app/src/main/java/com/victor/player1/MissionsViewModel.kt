package com.victor.player1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MissionsViewModel : ViewModel() {

    private val _misions = MutableLiveData<MutableList<Mision>>()
    val misions: LiveData<MutableList<Mision>> = _misions
    private val _misionsFiltrades = MutableLiveData<List<Mision>>(emptyList())
    val misionsFiltrades: LiveData<List<Mision>> = _misionsFiltrades
    private val _misionsCreades = MutableLiveData<List<Mision>>(emptyList())
    val misionsCreades: LiveData<List<Mision>> = _misionsCreades
    private val _duradaSeleccionada =
        MutableLiveData(DuradaMision.TEMPORAL)
    val duradaSeleccionada: LiveData<DuradaMision> = _duradaSeleccionada
    private val _frequenciaSeleccionada =
        MutableLiveData<FrequenciaMision?>(null)
    val frequenciaSeleccionada: LiveData<FrequenciaMision?> =
        _frequenciaSeleccionada

    private var seguentId = 1

    fun inicialitzarMissions(llista: MutableList<Mision>) {
        if (_misions.value == null) {
            _misions.value = llista
            seguentId = (llista.maxOfOrNull { it.id } ?: 0) + 1
            actualitzarMisionsFiltrades()
            actualitzarMisionsCreades()
        }
    }

    fun afegirMision(mision: Mision) {
        val llista = _misions.value ?: return

        val novaMision = mision.copy(
            id = seguentId,
            creadaPerUsuari = true
        )

        seguentId++

        llista.add(novaMision)
        _misions.value = llista

        actualitzarMisionsFiltrades()
        actualitzarMisionsCreades()
    }

    fun actualitzarMision(
        misionOriginal: Mision,
        misionActualitzada: Mision
    ) {
        val llista = _misions.value ?: return

        val index = llista.indexOf(misionOriginal)

        if (index == -1 || !llista[index].creadaPerUsuari) return

        llista[index] = misionActualitzada.copy(
            creadaPerUsuari = true
        )

        _misions.value = llista

        actualitzarMisionsFiltrades()
        actualitzarMisionsCreades()
    }

    fun eliminarMision(mision: Mision) {
        val llista = _misions.value ?: return

        val index = llista.indexOf(mision)

        if (index == -1 || !llista[index].creadaPerUsuari) return

        llista.removeAt(index)
        _misions.value = llista

        actualitzarMisionsFiltrades()
        actualitzarMisionsCreades()
    }

    fun seleccionarDurada(durada: DuradaMision) {
        _duradaSeleccionada.value = durada

        if (durada == DuradaMision.PERMANENT) {
            _frequenciaSeleccionada.value = null
        }

        actualitzarMisionsFiltrades()
    }

    fun seleccionarFrequencia(frequencia: FrequenciaMision?) {
        if (_duradaSeleccionada.value != DuradaMision.TEMPORAL) return

        _frequenciaSeleccionada.value = frequencia

        actualitzarMisionsFiltrades()
    }

    private fun actualitzarMisionsFiltrades() {
        val llista = _misions.value ?: return
        val durada = _duradaSeleccionada.value ?: DuradaMision.TEMPORAL
        val frequencia = _frequenciaSeleccionada.value

        val resultat = llista.filter { mision ->
            mision.durada == durada &&
                    (durada == DuradaMision.PERMANENT ||
                            frequencia == null ||
                            mision.frequencia == frequencia)
        }

        _misionsFiltrades.value = resultat
    }

    private fun actualitzarMisionsCreades() {
        val llista = _misions.value ?: return
        _misionsCreades.value = llista.filter { it.creadaPerUsuari }
    }
}
