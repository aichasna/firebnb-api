package crosemont.firebnb.Services


import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.access.prepost.PostAuthorize

import org.springframework.security.oauth2.jwt.Jwt

import crosemont.firebnb.DAO.ReservationDAOImpl
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Controleurs.Exceptions.RequeteMalFormuleException
import crosemont.firebnb.Controleurs.Exceptions.OpérationNonAutoriséeException

@Service
class ReservationService(private val ReservationDAO: ReservationDAOImpl) {

    fun validerstatus(réservation: Réservation, status: Réservation.Status): Boolean {
        return réservation.status == status
    }
    
    @PreAuthorize("hasAnyRole('ROLE_Admin','ROLE_Proprietaire', 'ROLE_Locataire')")
fun obtenirReservations(jeton: Jwt): List<Réservation> {
    // Extraire le courriel depuis les claims du jeton
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")
    
    // Vérification du courriel
    if (courrielAuthentification.isBlank() || !courrielAuthentification.contains('@') || !courrielAuthentification.substringAfter('@').contains('.')) {
        throw RequeteMalFormuleException("Le courriel extrait du jeton est invalide : $courrielAuthentification.")
    }

    // Récupérer toutes les réservations
    val reservations = ReservationDAO.chercherTous()
    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
    ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")
if (roles.contains("ROLE_Admin")) {
    return reservations
}
    // Filtrer les réservations pour celles correspondant à cet e-mail
    val reservationsPourUtilisateur = reservations.filter { it.locataire.email == courrielAuthentification }

    if (reservationsPourUtilisateur.isEmpty()) {
        throw RessourceInexistanteException("Aucune réservation trouvée pour l'utilisateur avec l'e-mail $courrielAuthentification.")
    }

    return reservationsPourUtilisateur
}





@PreAuthorize("hasAnyRole('ROLE_Admin','ROLE_Proprietaire', 'ROLE_Locataire')")
fun obtenirReservationParId(id: Int, jeton: Jwt): Réservation {
    
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")

    
    val reservation = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
    ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")
    if (roles.contains("ROLE_Admin")) {
    return reservation
}
    if (reservation.locataire.email != courrielAuthentification) {
        throw OpérationNonAutoriséeException("Vous n'êtes pas autorisé à accéder à cette réservation.")
    }

    return reservation
}


@PreAuthorize("hasAnyRole('ROLE_Proprietaire', 'ROLE_Locataire')")
fun ajouterUneReservation(reservation: Réservation, jeton: Jwt): Réservation {
    
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour ajouter une réservation.")
    if (reservation.locataire.email != courrielAuthentification) {
        throw RequeteMalFormuleException("Vous ne pouvez pas créer une réservation pour un autre utilisateur.")
    }
    if (reservation.dateArrive.isAfter(reservation.dateSortie)) {
        throw RequeteMalFormuleException("La date d'arrivée ne peut pas être après la date de départ.")
    }
    return ReservationDAO.creerUneReservation(reservation)
}


@PreAuthorize("hasAnyRole('ROLE_Admin','ROLE_Proprietaire', 'ROLE_Locataire')")
fun modifierUneReservation(id: Int, reservation: Réservation, jeton: Jwt): Réservation {

    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour modifier une réservation.")

    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
        ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")

    val reservationExistante = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    if (reservation.dateArrive.isAfter(reservation.dateSortie)) {
        throw RequeteMalFormuleException("La date d'arrivée ne peut pas être après la date de départ.")
    }

    if (roles.contains("ROLE_Admin")) {
        return ReservationDAO.modifierUneReservation(id, reservation)
    }

    if (reservationExistante.locataire.email == courrielAuthentification) {

        if (reservation.locataire.email != courrielAuthentification) {
            throw RequeteMalFormuleException("Vous ne pouvez pas modifier l'adresse e-mail associée à la réservation.")
        }
        return ReservationDAO.modifierUneReservation(id, reservation)
    }

    throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation de modifier cette réservation.")
}

@PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
fun supprimerReservation(id: Int, jeton: Jwt) {
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour supprimer une réservation.")

    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
        ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les rôles nécessaires pour effectuer cette opération.")

    val reservationExistante = ReservationDAO.chercherParID(id)
        ?: throw RessourceInexistanteException("La réservation $id n'existe pas.")

    if (roles.contains("ROLE_Admin")) {
        ReservationDAO.effacerUneReservation(id)
        return
    }

    if (reservationExistante.locataire.email != courrielAuthentification) {
        throw OpérationNonAutoriséeException("Vous n'êtes pas autorisé à supprimer cette réservation.")
    }

    ReservationDAO.effacerUneReservation(id)
}

@PreAuthorize("hasAnyRole('ROLE_Admin','ROLE_Proprietaire', 'ROLE_Locataire')")
fun obtenirReservationsParStatus(status: String, jeton: Jwt): List<Réservation> {
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw RequeteMalFormuleException("Votre jeton d'accès ne contient pas les informations nécessaires pour accéder aux réservations.")
    val enumStatus = try {
        Réservation.Status.valueOf(status.uppercase())
    } catch (e: IllegalArgumentException) {
        throw RequeteMalFormuleException("Le statut fourni est invalide : $status")
    }
    val reservations = ReservationDAO.chercherParStatus(enumStatus.name) ?: emptyList()

    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
    ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")
    if (roles.contains("ROLE_Admin")) {
    return reservations
}
    val reservationsPourUtilisateur = reservations.filter { it.locataire.email == courrielAuthentification }

    if (reservationsPourUtilisateur.isEmpty()) {
        throw RessourceInexistanteException("Aucune réservation trouvée pour le statut : $status et l'utilisateur : $courrielAuthentification")
    }

    return reservationsPourUtilisateur
}


}
