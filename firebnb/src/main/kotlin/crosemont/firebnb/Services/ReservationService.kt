package crosemont.firebnb.Services


import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.access.prepost.PostAuthorize

import crosemont.firebnb.DAO.ReservationDAOImpl
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Controleurs.Exceptions.RequeteMalFormuleException

@Service
class ReservationService(private val ReservationDAO: ReservationDAOImpl) {

    fun validerstatus(réservation: Réservation, status: Réservation.Status): Boolean {
        return réservation.status == status
    }
    @PreAuthorize("hasAuthority('read:Reservation')")
    fun obtenirReservation(): List<Réservation> = ReservationDAO.chercherTous()


    @PreAuthorize("hasAuthority('read:Reservation')")
    fun obtenirReservationParId(id: Int): `Réservation` {

        val reservation = ReservationDAO.chercherParID(id)

        if (reservation == null) throw RessourceInexistanteException("La reservation $id n'est pas inscrit")

        return reservation
        
    }
    
    
    

    @PreAuthorize("hasAuthority('create:Reservation')")
    fun ajouterUneReservation(reservation: Réservation): Réservation {
        return ReservationDAO.creerUneReservation(reservation)
    }

    @PreAuthorize("hasAuthority('edit:Reservation')")
    fun modifierUneReservation(id: Int, reservation: Réservation): Réservation {
        return ReservationDAO.modifierUneReservation(id, reservation)
    }

    @PreAuthorize("hasAuthority('delete:Reservation')")
    fun supprimerReservation(id: Int) {
        ReservationDAO.effacerUneReservation(id)
    }

    @PreAuthorize("hasAuthority('read:Reservation')")
    fun obtenirReservationsParStatus(status: String): List<Réservation> {
        // Valider et convertir le statut en Réservation.Status
        val enumStatus = try {
            Réservation.Status.valueOf(status.uppercase())
        } catch (e: IllegalArgumentException) {
            throw RequeteMalFormuleException("Le statut fourni est invalide : $status")
        }
    
        // Récupérer les réservations correspondant au statut
        val reservations = ReservationDAO.chercherParStatus(enumStatus.name)
        if (reservations.isNullOrEmpty()) {
            throw RessourceInexistanteException("Aucune réservation trouvée pour le statut : $status")
        }
        return reservations
    }
    
    
    


    

}
