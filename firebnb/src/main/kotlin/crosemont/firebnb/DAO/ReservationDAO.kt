package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.`Réservation`

interface ReservationDAO : DAO<`Réservation`> {
    override fun chercherTous(): List<`Réservation`>
    //fun chercherParId(id: Int ): `Réservation`?
    //override fun ajouter(element: `Réservation`): `Réservation`?
    //fun modifier(id: Int, element: Réservation): `Réservation`?
    //fun effacer(id: Int)


}