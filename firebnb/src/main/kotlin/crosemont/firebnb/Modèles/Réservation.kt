package crosemont.firebnb.Modèles

import crosemont.firebnb.Propriété
import java.time.LocalDate

data class Réservation (val id: Int,
                        val locataire: Utilisateur,
                        val propriété: Propriété,
                        val dateArrivée: LocalDate,
                        val dateSortie: LocalDate){
}