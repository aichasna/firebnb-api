package crosemont.firebnb.DAO
import crosemont.firebnb.Modèles.Utilisateur

interface DAO<Utilisateur> {
    fun chercherTous(): List<Utilisateur>
    fun chercherParId(id: String): Utilisateur?
    fun ajouter(element: Utilisateur): Utilisateur?
    fun modifier(id: String, element: Utilisateur): Utilisateur?
    fun effacer(id: String)
}