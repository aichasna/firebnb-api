package crosemont.firebnb.Services

import crosemont.firebnb.DAO.PropriétéDAO
import crosemont.firebnb.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Exceptions.ValidationException
import crosemont.firebnb.Propriété
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class PropriétéService (val propriétéDao: PropriétéDAO ){

    fun chercherToutesLesPropriétés(): List<Propriété> = propriétéDao.chercherTous()

    fun chercherPropriétéParId(id: Int): Propriété? {
        if (id <= 0) {
            throw ValidationException("L'ID de la propriété doit être supérieur à zéro.")
        }
        return propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")
    }

    fun chercherPropriétésParType(type: String): List<Propriété> {
        if (type.isBlank()) {
            throw ValidationException("Le type de la propriété ne peut pas être vide.")
        }
        val propriétés = propriétéDao.chercherParType(type)
        if (propriétés.isEmpty()) {
            throw RessourceInexistanteException("Aucune propriété trouvée pour le type '$type'.")
        }
        return propriétés
    }

    fun chercherDisponibilitésParPropriété(id: Int): List<LocalDate> {
        if (id <= 0) {
            throw ValidationException("L'ID de la propriété doit être supérieur à zéro.")
        }
        return propriétéDao.chercherDisponibilitésParPropriété(id)
    }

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

    fun chercherPropriétéParPrix(prixParNuit: Double): List<Propriété> {
        if (prixParNuit <= 0) {
            throw ValidationException("Le prix par nuit doit être supérieur à zéro.")
        }
        return propriétéDao.chercherParPrix(prixParNuit)
    }

    fun chercherPropriétéParÉquipements(equipements: String): List<Propriété> {
        if (equipements.isBlank()) {
            throw ValidationException("Le nom des équipements ne peut pas être vide.")
        }
        return propriétéDao.chercherParEquipements(equipements)
    }

    fun ajouterPropriété(nouvellePropriété: Propriété): Propriété? {
        val propriétéExistante = propriétéDao.chercherParId(nouvellePropriété.id)
        if (propriétéExistante != null) {
            throw ConflitAvecUneRessourceExistanteException("La propriété avec l'ID ${nouvellePropriété.id} existe déjà.")
        }
        return propriétéDao.ajouter(nouvellePropriété)    }

    fun modifierPropriété(id: Int, propriétéModifiée: Propriété): Propriété? {
        val propriétéExistante = propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")

        return propriétéDao.modifier(id, propriétéModifiée)
    }

    fun effacerPropriété(id: Int) {
        if (id <= 0) {
            throw ValidationException("L'ID de la propriété doit être supérieur à zéro.")
        }
        val propriétéExistante = propriétéDao.chercherParId(id)
            ?: throw RessourceInexistanteException("La propriété avec l'ID $id n'existe pas.")

        propriétéDao.effacer(id)
    }
}