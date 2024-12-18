package crosemont.firebnb.Modeles


import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import java.time.LocalDate

data class Réservation(
    val id: Int? = null, 
    val locataire: Utilisateur, 
    val propriété: Propriété, 
    val dateArrive: LocalDate, 
    val dateSortie: LocalDate, 
    val dateReservation: LocalDate, 
    val prix: Double, 
    val status: Status 
) {

    init {
        require(dateArrive.isBefore(dateSortie)) { "La date d'arrivée doit être avant la date de sortie." }
        require(prix >= 0) { "Le prix ne peut pas être négatif." }
    }

    enum class Status {
        EN_ATTENTE, ACCEPTÉ, REFUSÉ, COMPLÉTÉ, ANNULÉ
    }
}
