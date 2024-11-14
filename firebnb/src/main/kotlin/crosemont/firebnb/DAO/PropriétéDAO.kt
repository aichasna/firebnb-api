package crosemont.firebnb.DAO

import crosemont.firebnb.Propriété
import java.time.LocalDate

interface PropriétéDAO : DAO<Propriété> {
    override fun chercherTous(): List<Propriété>
    override fun chercherParId(id: Int): Propriété?
    override fun ajouter(element: Propriété): Propriété?
    override fun modifier(id: Int, element: Propriété): Propriété?
    override fun effacer(id: Int)
    fun chercherParType(type: String): List<Propriété>
    fun chercherDisponibilitésParPropriété(dateDebutRecherche: LocalDate, dateFinRecherche: LocalDate): List<Propriété>
    fun chercherParAdresse(adresseRecherche: String): List<Propriété>
    fun chercherParPrix(prixParNuit: Double): List<Propriété>
    fun chercherParEquipements(equipements: String): List<Propriété>
    fun obtenirPhotosPropriété(id: Int): List<ByteArray>
}