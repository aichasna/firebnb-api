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
import crosemont.firebnb.Controleurs.Exceptions.JetonNonValideException

@Service
class UtilisateurService( val dao: UtilisateursDAO) {

  @PreAuthorize("hasRole('ROLE_Admin')")
    fun chercherTous(): List<Utilisateur> = dao.chercherTous()

    @PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
    fun chercherParId(id: Int): Utilisateur {
      return dao.chercherParId(id)?:  throw RessourceInexistanteException("L'utilisateur $id n'est pas inscrit au service.")  
    }
   
   @PreAuthorize("hasRole('ROLE_Admin')")
    fun chercherTousParRole(role: String): List<Utilisateur> = dao.chercherParRole(role)
  
    @PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
    fun chercherReservationsParUtilisateur(id_utilisateur: Int, jeton: Jwt): List<Réservation> {  
      val utilisateur = dao.chercherParId(id_utilisateur)
      ?: throw RessourceInexistanteException("Utilisateur avec l'ID $id_utilisateur n'existe pas.")

      val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
      ?: throw JetonNonValideException("Votre jeton n'autorise pas l'accès à cet audience.")

      val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
      ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")

     if ("ROLE_Admin" !in roles) {
     if (utilisateur.email != courrielAuthentification) {
      throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation pour accéder aux réservations de cet utilisateur.")
      }
    }
     val reservations = dao.chercherReservationsParUtilisateur(id_utilisateur) 
      ?: throw RessourceInexistanteException("Erreur lors de la récupération des réservations.")
  
      return reservations
  }

  @PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
   fun chercherUneReservationParUtilisateur(id_utilisateur: Int, id_reservation: Int, jeton: Jwt): Réservation {
    // Étape 1 : Chercher l'utilisateur par ID
    val utilisateur = dao.chercherParId(id_utilisateur)
        ?: throw RessourceInexistanteException("Utilisateur avec l'ID $id_utilisateur n'existe pas.")

    // Étape 2 : Récupérer le courriel depuis le JWT
    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw JetonNonValideException("Votre jeton n'autorise pas l'accès à cet audience.")

   val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
     ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")
  
    if ("ROLE_Admin" !in roles) {
      if (utilisateur.email != courrielAuthentification) {
       throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation pour accéder aux réservations de cet utilisateur.")
      }
     }

    // Étape 5 : Chercher la réservation par ID
    val reservation = dao.chercherUneReservationParUtilisateur(id_utilisateur, id_reservation)
        ?: throw RessourceInexistanteException("Réservation avec l'ID $id_reservation n'existe pas pour l'utilisateur avec l'ID ${id_utilisateur}.")

    return reservation
  }
    
    fun ajouter(utilisateur: Utilisateur, jeton: Jwt): Utilisateur {
      val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
        ?: throw JetonNonValideException("Votre jeton n'autorise pas l'accès à cet audience.")
        
      if(utilisateur.email != null && utilisateur.email != courrielAuthentification) throw RequeteMalFormuleException("Vous devez créer votre profil avec la même adresse courriel que celle que vous utilisez pour l'authentification.")
      if(dao.chercherParEmail(courrielAuthentification) != null) throw ConflitAvecUneRessourceExistanteException("L'email $courrielAuthentification existe déjà")
      
      return dao.ajouter(utilisateur) ?: throw RequeteMalFormuleException("Le joueur ${utilisateur.prénom} n'a pas pu être créé.")
    }

    @PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
    fun modifier(id_utilisateur: Int, utilisateur: Utilisateur,jeton: Jwt): Utilisateur {
      chercherParId(id_utilisateur)
      val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
      ?: throw JetonNonValideException("Votre jeton n'autorise pas l'accès à cet audience.")

      val utilisateurConnecté = dao.chercherParEmail(courrielAuthentification)?:throw RessourceInexistanteException("Utilisateur avec le courriel $courrielAuthentification n'est pas enregistré dans le service.")
      
      if (utilisateurConnecté.id != id_utilisateur) {
        throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation ne modifier cet utilisateur.")
    }

      if (utilisateur.email != courrielAuthentification ) {
        throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation ne modifier votre email.")
    }
      return dao.modifier(id_utilisateur, utilisateur)?: throw RequeteMalFormuleException("Impossible de modifier l'utilisateur")
    }

    @PreAuthorize("hasAnyRole('ROLE_Admin', 'ROLE_Proprietaire', 'ROLE_Locataire')")
    fun effacer(id_utilisateur: Int,jeton: Jwt) {
		val utilisateur = chercherParId(id_utilisateur)

    val courrielAuthentification = jeton.claims["https://firebnb.com/email"] as? String
    ?: throw JetonNonValideException("Votre jeton n'autorise pas l'accès à cet audience.")

    val roles = jeton.claims["https://firebnb.com/roles"] as? List<String>
    ?: throw OpérationNonAutoriséeException("Votre jeton d'accès ne contient pas les éléments nécessaires à l'authentification.")
 
   if ("ROLE_Admin" !in roles) {
     if (utilisateur.email != courrielAuthentification) {
      throw OpérationNonAutoriséeException("Vous n'avez pas l'autorisation pour supprimer cet utilisateur.")
     }
    }
    dao.effacer(id_utilisateur)
    }
}
