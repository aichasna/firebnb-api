package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.`Réservation`

interface ReservationDAO : DAO<`Réservation`> {
    override fun chercherTous(): List<`Réservation`>
    override fun chercherParId(id: Int): `Réservation`?
    fun chercherParStatus(status : String): List<`Réservation`>?
    fun creerUneReservation(element: `Réservation`): `Réservation`?
    fun modifierUneReservation(id: Int, element: `Réservation`): `Réservation`?
    fun effacerUneReservation(id: Int)
   
}
