package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur

interface UtilisateursDAO: DAO<Utilisateur> {
    override fun chercherTous(): List<Utilisateur>
    override fun chercherParId(id: Int): Utilisateur?
    override fun ajouter(utilisateur: Utilisateur): Utilisateur?
    override fun modifier(id: Int, utilisateur: Utilisateur): Utilisateur?
    override fun effacer(id: Int)

    fun chercherParRole(role : String): List<Utilisateur>
    fun chercherReservationsParUtilisateur(idUtilisateur : Int) : List<Réservation>
    fun chercherUneReservationParUtilisateur(idUtilisateur : Int , idReservation : Int ) : Réservation?
    fun chercherParEmail(email: String): Utilisateur?

}