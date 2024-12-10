package crosemont.firebnb.Services

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.access.prepost.PostAuthorize

import crosemont.firebnb.DAO.UtilisateursDAO
import crosemont.firebnb.DAO.UtilisateursDAOImpl
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Modeles.Réservation
import org.springframework.stereotype.Service
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Controleurs.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Controleurs.Exceptions.RequeteMalFormuleException



@Service
class UtilisateurService( val dao: UtilisateursDAO) {

    @PreAuthorize("hasAuthority('chercher:utilisateur')")
    fun chercherTous(): List<Utilisateur> = dao.chercherTous()

    fun chercherParId(id: Int): Utilisateur {
      val utilisateur = dao.chercherParId(id)
      if ( utilisateur == null ) throw RessourceInexistanteException("L'utilisateur $id n'est pas inscrit au service.")
        return utilisateur
    }
   //@PreAuthorize("hasAuthority('chercher:role')") //admin
    fun chercherTousParRole(role: String): List<Utilisateur> = dao.chercherParRole(role)
   // @PreAuthorize("hasAuthority('chercher:reservations')") //admin, utilisateur en utilisant son jeton 
    fun chercherReservationsParUtilisateur(id_utilisateur: Int): List<Réservation> {
      val utilisateur = dao.chercherParId(id_utilisateur)
      if (utilisateur == null ) {
        throw RessourceInexistanteException("L'utilisateur $id_utilisateur n'existe pas.")
          }
        return dao.chercherReservationsParUtilisateur(id_utilisateur)
    }

   // @PreAuthorize("hasAuthority('chercher:reservation')") //admin, utilisateur en utilisant son jeton 
    fun chercherUneReservationParUtilisateur(id_utilisateur: Int, id_reservation: Int): Réservation?{
      val utilisateur = dao.chercherParId(id_utilisateur)
      if (utilisateur == null ) {
        throw RessourceInexistanteException("L'utilisateur $id_utilisateur n'existe pas.")
        }
      val reservation : Réservation?
        reservation = dao.chercherUneReservationParUtilisateur(id_utilisateur, id_reservation)
        if(reservation!=null){
          return reservation
      } else throw RessourceInexistanteException("La réservation $id_reservation n'existe pas.")
    }
//àvoir avec la prof
    fun ajouter(utilisateur: Utilisateur): Utilisateur? {
      val utilisateurExistant = dao.chercherParEmail(utilisateur.email)
      if (utilisateurExistant != null ) {
        throw ConflitAvecUneRessourceExistanteException("L'email ${utilisateurExistant.email} existe déjà")
      }
      var utilisateurCree = dao.ajouter(utilisateur) ?: throw RequeteMalFormuleException("Impossible de créer l'utilisateur")
      return utilisateurCree
    }
    //@PreAuthorize("hasAuthority('modifier:profil')") //admin, utilisateur en utilisant son jeton
    fun modifier(id_utilisateur: Int, utilisateur: Utilisateur): Utilisateur {
		val utilisateur_original = dao.chercherParId(id_utilisateur)
		if (utilisateur_original == null ) {
            throw RessourceInexistanteException("L'utilisateur $id_utilisateur n'existe pas.")
		}
      return dao.modifier(id_utilisateur, utilisateur)?: throw RequeteMalFormuleException("Impossible de modifier l'utilisateur")
    }
   // @PreAuthorize("hasAuthority('effacer:profil')") //admin, utilisateur en utilisant son jeton
    fun effacer(id_utilisateur: Int) {
		val utilisateur_original = dao.chercherParId(id_utilisateur)
		if (utilisateur_original == null ) {
          throw RessourceInexistanteException("L'utilisateur avec l'id $id_utilisateur n'existe pas.")
		}
    dao.effacer(id_utilisateur)
    }
}
