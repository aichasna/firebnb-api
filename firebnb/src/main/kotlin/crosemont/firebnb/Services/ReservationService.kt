package crosemont.firebnb.Services


import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.access.prepost.PostAuthorize
import org.springframework.security.oauth2.jwt.Jwt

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
fun obtenirReservations(jeton: Jwt): List<Réservation> {
    // Extraire le courriel depuis les claims du jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")

    // Vérification du courriel
    if (courrielAuthentification.isBlank() || !courrielAuthentification.contains('@') || !courrielAuthentification.substringAfter('@').contains('.')) {
        throw RequeteMalFormuleException("Le courriel extrait du jeton est invalide : $courrielAuthentification.")
    }

    // Récupérer toutes les réservations
    val reservations = ReservationDAO.chercherTous()

    // Filtrer les réservations pour celles correspondant à cet e-mail
    val reservationsPourUtilisateur = reservations.filter { it.locataire.email == courrielAuthentification }

    if (reservationsPourUtilisateur.isEmpty()) {
        throw RessourceInexistanteException("Aucune réservation trouvée pour l'utilisateur avec l'e-mail $courrielAuthentification.")
    }

    return reservationsPourUtilisateur
}





@PreAuthorize("hasAuthority('read:Reservation')")
fun obtenirReservationParId(id: Int, jeton: Jwt): Réservation {
    // Extraire le courriel depuis les claims du jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")

    // Vérifier si la réservation existe
    val reservation = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    // Vérifier si l'utilisateur authentifié est le locataire de la réservation
    if (reservation.locataire.email != courrielAuthentification) {
        throw RequeteMalFormuleException("Vous n'êtes pas autorisé à accéder à cette réservation.")
    }

    return reservation
}


    
    
    

@PreAuthorize("hasAuthority('create:Reservation')")
fun ajouterUneReservation(reservation: Réservation, jeton: Jwt): Réservation {
    // Extraire l'e-mail de l'utilisateur authentifié depuis le jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour ajouter une réservation.")

    // Vérifier que l'utilisateur est le locataire associé à la réservation
    if (reservation.locataire.email != courrielAuthentification) {
        throw RequeteMalFormuleException("Vous ne pouvez pas créer une réservation pour un autre utilisateur.")
    }

    // Vérifications supplémentaires (par exemple, vérifier les dates)
    if (reservation.dateArrive.isAfter(reservation.dateSortie)) {
        throw RequeteMalFormuleException("La date d'arrivée ne peut pas être après la date de départ.")
    }

    // Appeler le DAO pour créer la réservation
    return ReservationDAO.creerUneReservation(reservation)
}


@PreAuthorize("hasAuthority('edit:Reservation')")
fun modifierUneReservation(id: Int, reservation: Réservation, jeton: Jwt): Réservation {
    // Extraire l'e-mail de l'utilisateur authentifié depuis le jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour modifier une réservation.")

    // Vérifier si la réservation existe
    val reservationExistante = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    // Vérifier si l'utilisateur authentifié est le locataire de la réservation
    if (reservationExistante.locataire.email != courrielAuthentification) {
        throw RequeteMalFormuleException("Vous n'êtes pas autorisé à modifier cette réservation.")
    }

    // Vérifications supplémentaires (par exemple, vérifier les dates)
    if (reservation.dateArrive.isAfter(reservation.dateSortie)) {
        throw RequeteMalFormuleException("La date d'arrivée ne peut pas être après la date de départ.")
    }

    // Appeler le DAO pour modifier la réservation
    return ReservationDAO.modifierUneReservation(id, reservation)
}


@PreAuthorize("hasAuthority('delete:Reservation')")
fun supprimerReservation(id: Int, jeton: Jwt) {
    // Extraire l'e-mail de l'utilisateur authentifié depuis le jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour supprimer une réservation.")

    // Vérifier si la réservation existe
    val reservationExistante = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    // Vérifier si l'utilisateur authentifié est le locataire de la réservation
    if (reservationExistante.locataire.email != courrielAuthentification) {
        throw RequeteMalFormuleException("Vous n'êtes pas autorisé à supprimer cette réservation.")
    }

    // Appeler le DAO pour supprimer la réservation
    ReservationDAO.effacerUneReservation(id)
}


    @PreAuthorize("hasAuthority('read:Reservation')")
fun obtenirReservationsParStatus(status: String, jeton: Jwt): List<Réservation> {
    // Extraire le courriel depuis les claims du jeton
    val courrielAuthentification = jeton.claims["http://idefix.dti.crosemont.quebec:9028/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")

    // Valider et convertir le statut en Réservation.Status
    val enumStatus = try {
        Réservation.Status.valueOf(status.uppercase())
    } catch (e: IllegalArgumentException) {
        throw RequeteMalFormuleException("Le statut fourni est invalide : $status")
    }

    // Récupérer les réservations correspondant au statut
    val reservations = ReservationDAO.chercherParStatus(enumStatus.name) ?: emptyList()

    // Filtrer les réservations pour celles appartenant à l'utilisateur authentifié
    val reservationsPourUtilisateur = reservations.filter { it.locataire.email == courrielAuthentification }

    if (reservationsPourUtilisateur.isEmpty()) {
        throw RessourceInexistanteException("Aucune réservation trouvée pour le statut : $status et l'utilisateur : $courrielAuthentification")
    }

    return reservationsPourUtilisateur
}


    
    
    


    

}
