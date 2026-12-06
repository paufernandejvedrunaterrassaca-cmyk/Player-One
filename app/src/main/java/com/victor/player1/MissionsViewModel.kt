package com.victor.player1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MissionsViewModel : ViewModel() {

    private val _misions = MutableLiveData<MutableList<Mision>>()
    val misions: LiveData<MutableList<Mision>> = _misions

    private var seguentId = 4

    fun inicialitzarMissions(llista: MutableList<Mision>) {
        if (_misions.value == null) {
            _misions.value = llista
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
    }

    fun eliminarMision(mision: Mision) {
        val llista = _misions.value ?: return

        val index = llista.indexOf(mision)

        if (index == -1 || !llista[index].creadaPerUsuari) return

        llista.removeAt(index)
        _misions.value = llista
    }
}
