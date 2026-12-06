package com.victor.player1

enum class Estat {
    PENDENT,
    EN_PROGRES,
    COMPLETADA
}

enum class DuradaMision {
    TEMPORAL,
    PERMANENT
}

enum class FrequenciaMision {
    DIARIA,
    SETMANAL,
    MENSUAL
}

data class Mision(
    val id: Int,
    val emoji: String,
    val titol: String,
    val descripcio: String,
    val progres: Int,
    val objectiu: Int,
    val xp: Int,
    val monedes: Int,
    val estat: Estat,
    val creadaPerUsuari: Boolean = false,
    val durada: DuradaMision = DuradaMision.TEMPORAL,
    val frequencia: FrequenciaMision? = null
)