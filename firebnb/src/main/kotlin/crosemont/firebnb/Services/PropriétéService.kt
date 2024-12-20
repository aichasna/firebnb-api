package crosemont.firebnb.Services

import crosemont.firebnb.DAO.PropriétéDAO
import crosemont.firebnb.Controleurs.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Exceptions.ValidationException
import crosemont.firebnb.Propriété
import org.springframework.stereotype.Service
import java.time.LocalDate
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.oauth2.jwt.Jwt

@Service
class PropriétéService(val propriétéDao: PropriétéDAO) {

    val EMAIL_CLAIM = "http://idefix.dti.crosemont.quebec:9003//email"

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')") 
    fun chercherToutesLesPropriétés(): List<Propriété> = propriétéDao.chercherTous()

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')")
    fun chercherPropriétéParId(id: Int): Propriété? {
        return propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')")
    fun chercherPropriétésParType(type: String): List<Propriété> {
        if (type.isBlank()) {
            throw ValidationException("Le type de la propriété ne peut pas être vide.")
        }
        val propriétés = propriétéDao.chercherParType(type)
        return propriétés
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')") 
    fun chercherDisponibilitésParPropriété(dateDebutRecherche: Long, dateFinRecherche: Long): List<Propriété> {
        return propriétéDao.chercherDisponibilitésParPropriété(dateDebutRecherche, dateFinRecherche)
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')")
    fun chercherPropriétésParAdresse(adresse: String): List<Propriété> {
        if (adresse.isBlank()) {
            throw ValidationException("L'adresse de la propriété ne peut pas être vide.")
        }
        val propriétés = propriétéDao.chercherParAdresse(adresse)
        if (propriétés.isEmpty()) {
            throw RessourceInexistanteException("Aucune propriété trouvée à '$adresse'.")
        }
        return propriétés
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')")
    fun chercherPropriétéParPrix(prixParNuit: Double): List<Propriété> {
        if (prixParNuit <= 0) {
            throw ValidationException("Le prix par nuit doit être supérieur à zéro.")
        }
        return propriétéDao.chercherParPrix(prixParNuit)
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')") 
    fun chercherPropriétéParÉquipements(equipements: String): List<Propriété> {
        if (equipements.isBlank()) {
            throw ValidationException("Le nom des équipements ne peut pas être vide.")
        }
        return propriétéDao.chercherParEquipements(equipements)
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')") 
    fun chercherPropriétésParCritères(
        capacitéMax: Int?,
        prixParNuit:Double?,
        adresse: String?,
        dateDebut: Long?,
        dateFin: Long?
    ): List<Propriété> {
        if (capacitéMax == null && prixParNuit == null && adresse.isNullOrBlank() && (dateDebut == null || dateFin == null)) {
            throw ValidationException("Au moins un paramètre de recherche doit être fourni.")
        }
        println("$capacitéMax, $prixParNuit, $adresse, $dateDebut, $dateFin")
        return propriétéDao.chercherParCritères(capacitéMax, prixParNuit, adresse, dateDebut, dateFin).ifEmpty {
            throw RessourceInexistanteException("Aucune propriété trouvée avec les critères spécifiés.")
           
        }
    }
    

    @PreAuthorize("hasRole('ROLE_Propriétaire')")
    fun ajouterPropriété(nouvellePropriété: Propriété, jeton: Jwt): Propriété? {
        val email = jeton.claims[EMAIL_CLAIM] as? String
            ?: throw JetonNonValideException("Le jeton ne contient pas d'email valide.")
        
        if (nouvellePropriété.propriétaire.email != email) {
            throw OpérationNonAutoriséeException("Vous ne pouvez pas ajouter une propriété pour un autre utilisateur.")
        }
        return propriétéDao.ajouter(nouvellePropriété)
            ?: throw ValidationException("Échec de la création de la propriété.")
    }

    @PreAuthorize("hasRole('ROLE_Propriétaire')") 
    fun modifierPropriété(id: Int, propriétéModifiée: Propriété, jeton: Jwt): Propriété? {
        val email = jeton.claims[EMAIL_CLAIM] as? String
            ?: throw JetonNonValideException("Le jeton ne contient pas d'email valide.")
        
        val propriétéExistante = propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")

        if (propriétéExistante.propriétaire.email != email) {
            throw OpérationNonAutoriséeException("Vous ne pouvez pas modifier une propriété qui ne vous appartient pas.")
        }
        return propriétéDao.modifier(id, propriétéModifiée)
            ?.let { propriétéDao.chercherParId(id) }
            ?: throw RessourceInexistanteException("Échec de la mise à jour de la propriété avec l'ID $id.")
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire')")
    fun effacerPropriété(id: Int, jeton: Jwt) {
        val email = jeton.claims[EMAIL_CLAIM] as? String
            ?: throw JetonNonValideException("Le jeton ne contient pas d'email valide.")
        
        val propriétéExistante = propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")

        if (propriétéExistante.propriétaire.email != email && !principal.hasRole("ROLE_Admin")) {
            throw OpérationNonAutoriséeException("Vous ne pouvez pas supprimer une propriété qui ne vous appartient pas.")
        }
        propriétéDao.effacer(id)
    }
}
