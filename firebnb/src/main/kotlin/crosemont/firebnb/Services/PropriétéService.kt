package crosemont.firebnb.Services

import crosemont.firebnb.DAO.PropriétéDAO
import crosemont.firebnb.Controleurs.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Exceptions.ValidationException
import crosemont.firebnb.Propriété
import org.springframework.stereotype.Service
import java.time.LocalDate
import org.springframework.security.access.prepost.PreAuthorize

@Service
class PropriétéService(val propriétéDao: PropriétéDAO) {

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')") 
    fun chercherToutesLesPropriétés(): List<Propriété> = propriétéDao.chercherTous()

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire') or hasRole('ROLE_Locataire')")
    fun chercherPropriétéParId(id: Int): Propriété? {
        return propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire')")
    fun chercherPropriétésParType(type: String): List<Propriété> {
        if (type.isBlank()) {
            throw ValidationException("Le type de la propriété ne peut pas être vide.")
        }
        val propriétés = propriétéDao.chercherParType(type)
        return propriétés
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Locataire')") 
    fun chercherDisponibilitésParPropriété(dateDebutRecherche: Long, dateFinRecherche: Long): List<Propriété> {
        return propriétéDao.chercherDisponibilitésParPropriété(dateDebutRecherche, dateFinRecherche)
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire')")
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

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Locataire')")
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
    fun ajouterPropriété(nouvellePropriété: Propriété): Propriété? {
        return propriétéDao.ajouter(nouvellePropriété)
            ?: throw ValidationException("Échec de la création de la propriété.")
    }

    @PreAuthorize("hasRole('ROLE_Propriétaire')") 
    fun modifierPropriété(id: Int, propriétéModifiée: Propriété): Propriété? {
        return propriétéDao.modifier(id, propriétéModifiée)
            ?.let { propriétéDao.chercherParId(id) }
            ?: throw RessourceInexistanteException("Échec de la mise à jour de la propriété avec l'ID $id.")
    }

    @PreAuthorize("hasRole('ROLE_Admin') or hasRole('ROLE_Propriétaire')")
    fun effacerPropriété(id: Int) {
        val propriétéExistante = propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")
        propriétéDao.effacer(id)
    }
}
