package crosemont.firebnb.Services

import crosemont.firebnb.DAO.ReservationDAOImpl
import crosemont.firebnb.DAO.ReservationDAO
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException


@Service
class ReservationService( private val ReservationDAO : ReservationDAOImpl){

    fun validerstatus(réservation : `Réservation`, status : `Réservation`.Status): Boolean{
        return `réservation`.status == status
    }

    fun obtenirReservation() : List<`Réservation`> = ReservationDAO.chercherTous()

    fun obtenirReservationParId(id: Int): `Réservation`{
        val reservation = ReservationDAO.chercherParID(id)
        if ( reservation == null ) throw  RessourceInexistanteException("la Reservation $id n'est pas inscrit au service.")

        return reservation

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
/* 
    fun obtenirReservationsParStatus(status: Réservation.Status): List<Réservation> {
        return ReservationDAO.chercherParStatus(status)
        */

    

}
