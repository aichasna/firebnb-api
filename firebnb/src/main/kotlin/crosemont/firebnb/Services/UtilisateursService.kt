package crosemont.firebnb.Services

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.access.prepost.PostAuthorize
import org.springframework.security.core.AuthenticatedPrincipal
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import crosemont.firebnb.DAO.UtilisateursDAO
import crosemont.firebnb.DAO.UtilisateursDAOImpl
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Controleurs.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Controleurs.Exceptions.RequeteMalFormuleException
import crosemont.firebnb.Controleurs.Exceptions.OpérationNonAutoriséeException



@Service
class UtilisateurService( val dao: UtilisateursDAO) {

  @PreAuthorize("hasRole('ROLE_Admin')")
    fun chercherTous(): List<Utilisateur> = dao.chercherTous()

    fun chercherParId(id: Int): Utilisateur {
      return dao.chercherParId(id)?:  throw RessourceInexistanteException("L'utilisateur $id n'est pas inscrit au service.")  
    }
   //@PreAuthorize("hasAuthority('chercher:role')") //admin
   @PreAuthorize("hasRole('ROLE_Admin')")
    fun chercherTousParRole(role: String): List<Utilisateur> = dao.chercherParRole(role)
  
    fun chercherReservationsParUtilisateur(id_utilisateur: Int, jeton: Jwt): List<Réservation> {  
      val utilisateur = dao.chercherParId(id_utilisateur)
      ?: throw RessourceInexistanteException("Utilisateur avec l'ID $id_utilisateur n'existe pas.")
      val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
      ?: throw OpérationNonAutoriséeException("Votre jeton d'accès n'est pas autorisé.")
      val utilisateurConnecté = dao.chercherParEmail(courrielAuthentification)
      ?: throw RessourceInexistanteException("Utilisateur avec le courriel $courrielAuthentification n'existe pas.")
      if (utilisateur.id != utilisateurConnecté.id) {
        throw OpérationNonAutoriséeException("Vous n'êtes pas autorisé à accéder aux réservations de cet utilisateur.")
    }
      if (utilisateurConnecté.email != courrielAuthentification) {
          throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation pour accéder aux réservations de cet utilisateur.")
      }
      val reservations = dao.chercherReservationsParUtilisateur(utilisateurConnecté.id) 
      ?: throw RessourceInexistanteException("Erreur lors de la récupération des réservations.")
  
      return reservations
  }

   // @PreAuthorize("hasAuthority('chercher:reservation')") //admin, utilisateur en utilisant son jeton 
   fun chercherUneReservationParUtilisateur(id_utilisateur: Int, id_reservation: Int, jeton: Jwt): Réservation {
    // Étape 1 : Chercher l'utilisateur par ID
    val utilisateur = dao.chercherParId(id_utilisateur)
        ?: throw RessourceInexistanteException("Utilisateur avec l'ID $id_utilisateur n'existe pas.")

    // Étape 2 : Récupérer le courriel depuis le JWT
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw OpérationNonAutoriséeException("Votre jeton d'accès n'est pas autorisé.")

    // Étape 3 : Chercher l'utilisateur connecté par courriel
    val utilisateurConnecté = dao.chercherParEmail(courrielAuthentification)
        ?: throw RessourceInexistanteException("Utilisateur avec le courriel $courrielAuthentification n'existe pas.")

    // Étape 4 : Vérification des permissions
    if (utilisateur.id != utilisateurConnecté.id) {
        throw OpérationNonAutoriséeException("Vous n'êtes pas autorisé à accéder aux réservations de cet utilisateur.")
    }
    if (utilisateurConnecté.email != courrielAuthentification) {
        throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation pour accéder aux réservations de cet utilisateur.")
    }

    // Étape 5 : Chercher la réservation par ID
    val reservation = dao.chercherUneReservationParUtilisateur(utilisateurConnecté.id, id_reservation)
        ?: throw RessourceInexistanteException("Réservation avec l'ID $id_reservation n'existe pas pour l'utilisateur avec l'ID ${utilisateurConnecté.id}.")

    return reservation
}
    //à voir avec la prof
    fun ajouter(utilisateur: Utilisateur): Utilisateur {
      val utilisateurExistant = dao.chercherParEmail(utilisateur.email)
      if (utilisateurExistant != null ) {
        throw ConflitAvecUneRessourceExistanteException("L'email ${utilisateurExistant.email} existe déjà")
      }
      return dao.ajouter(utilisateur) ?: throw RequeteMalFormuleException("Impossible de créer l'utilisateur")
    }
    //@PreAuthorize("hasAuthority('modifier:profil')") //admin, utilisateur en utilisant son jeton
    fun modifier(id_utilisateur: Int, utilisateur: Utilisateur): Utilisateur {
		chercherParId(id_utilisateur)
      return dao.modifier(id_utilisateur, utilisateur)?: throw RequeteMalFormuleException("Impossible de modifier l'utilisateur")
    }
   // @PreAuthorize("hasAuthority('effacer:profil')") //admin, utilisateur en utilisant son jeton
    fun effacer(id_utilisateur: Int) {
		chercherParId(id_utilisateur)
    dao.effacer(id_utilisateur)
    }
}
