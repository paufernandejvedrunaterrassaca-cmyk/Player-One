package com.victor.player1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MissionsViewModel : ViewModel() {

    private val _misions = MutableLiveData<MutableList<Mision>>()
    val misions: LiveData<MutableList<Mision>> = _misions

    fun inicialitzarMissions(llista: MutableList<Mision>) {
        if (_misions.value == null) {
            _misions.value = llista.toMutableList()
        }
    }

    fun afegirMision(mision: Mision) {
        val llista = _misions.value?.toMutableList() ?: return

        val seguentId = (llista.maxOfOrNull { it.id } ?: 0) + 1

        val novaMision = mision.copy(
            id = seguentId,
            creadaPerUsuari = true
        )

        llista.add(novaMision)
        _misions.value = llista
    }

    fun actualitzarMision(mision: Mision) {
        val llista = _misions.value?.toMutableList() ?: return

        val index = llista.indexOfFirst { it.id == mision.id }

        if (index == -1 || !llista[index].creadaPerUsuari) return

        llista[index] = mision.copy(creadaPerUsuari = true)
        _misions.value = llista
    }

    fun eliminarMision(id: Int) {
        val llista = _misions.value?.toMutableList() ?: return

        val index = llista.indexOfFirst { it.id == id }

        if (index == -1 || !llista[index].creadaPerUsuari) return

        llista.removeAt(index)
        _misions.value = llista
    }
}
