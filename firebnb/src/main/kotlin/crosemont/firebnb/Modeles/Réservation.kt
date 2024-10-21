package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Propriété
import java.time.LocalDate

data class Réservation (val id: Int,
                        val locataire: Utilisateur,
                        val propriété: Propriété,
                        val dateArrivée: LocalDate,
                        val dateSortie: LocalDate){
}