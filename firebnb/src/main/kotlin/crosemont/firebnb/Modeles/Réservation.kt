package crosemont.firebnb.Modeles

import crosemont.firebnb.Propriété
import java.time.LocalDate

data class Réservation (val id: Int,
                        val locataire_id: Utilisateur,
                        val propriété_id: Propriété,
                        val dateArrivée: LocalDate,
                        val dateDépart: LocalDate,
                        val dateRéservation: LocalDate,
                        val prix: Double,
                        val status: Status,
                        val addresse : String
    ){
    enum class Status { EN_ATTENTE, ACCEPTE, REFUSE, COMPLETE, ANNULE }

}