package crosemont.firebnb.Services

import crosemont.firebnb.DAO.ReservationDAOImpl
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException

@Service
class ReservationService(private val ReservationDAO: ReservationDAOImpl) {

    fun validerstatus(réservation: Réservation, status: Réservation.Status): Boolean {
        return réservation.status == status
    }
    fun obtenirReservationsParStatus(status: String): List<Réservation>

    fun obtenirReservation(): List<Réservation> = ReservationDAO.chercherTous()

    fun obtenirReservationParId(id: Int): Réservation {
        val reservation = ReservationDAO.chercherParId(id)
        return reservation ?: throw RessourceInexistanteException("Réservation introuvable pour l'ID : $id")
    }

    fun ajouterUneReservation(reservation: Réservation): Réservation {
        return ReservationDAO.creerUneReservation(reservation)
    }

    fun modifierUneReservation(id: Int, reservation: Réservation): Réservation {
        return ReservationDAO.modifierUneReservation(id, reservation)
    }

    fun supprimerReservation(id: Int) {
        ReservationDAO.effacerUneReservation(id)
    }

   fun obtenirReservationsParStatus(status: Réservation.Status): List<Réservation> {
        return ReservationDAO.chercherParStatus(status)
    }

    

}
