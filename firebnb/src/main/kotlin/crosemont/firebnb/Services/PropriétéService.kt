package crosemont.firebnb.Services

import crosemont.firebnb.DAO.PropriétéDAO
import crosemont.firebnb.Propriété
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class PropriétéService (val propriétéDao: PropriétéDAO ){

    fun chercherToutesLesPropriétés(): List<Propriété> = propriétéDao.chercherTous()

    fun chercherPropriétéParId(id: Int): Propriété? {
        return propriétéDao.chercherParId(id)
    }

    fun chercherPropriétésParAdresse(adresse: String): List<Propriété> {
        return propriétéDao.chercherParAdresse(adresse)
    }

    fun chercherPropriétésParType(type: String): List<Propriété> {
        return propriétéDao.chercherParType(type)
    }

    fun obtenirDisponibilités(idPropriété: Int): List<LocalDate> {
        return propriétéDao.chercherDisponibilitésParPropriété(idPropriété)
    }

    fun obtenirÉquipements(idPropriété: Int): List<String> {
        return propriétéDao.obtenirÉquipements(idPropriété)
    }

    fun ajouterPropriété(nouvellePropriété: Propriété): Propriété? {
        return propriétéDao.ajouter(nouvellePropriété)
    }

    fun modifierPropriété(id: Int, propriétéModifiée: Propriété): Propriété? {
        return propriétéDao.modifier(id, propriétéModifiée)
    }

    fun effacerPropriété(id: Int) {
        propriétéDao.effacer(id)
    }
}