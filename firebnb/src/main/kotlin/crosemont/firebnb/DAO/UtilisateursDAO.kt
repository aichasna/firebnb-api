package crosemont.firebnb.DAO
import crosemont.firebnb.Modèles.Utilisateur

interface UtilisateurDAO: DAO<Utilisateur> {
    override fun chercherTous(): List<Utilisateur>
    override fun chercherParId(id: Int): Utilisateur?
    override fun ajouter(utilisateur: Utilisateur): Utilisateur?
    override fun modifier(id: Int, utilisateur: Utilisateur): Utilisateur?
    override fun effacer(id: Int)
}