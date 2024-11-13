package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.`Réservation`

interface ReservationDAO : DAO<`Réservation`> {
    override fun chercherTous(): List<`Réservation`>
    fun chercherParId(id: Int ): `Réservation`?
    override fun creerUneReservation(element: `Réservation`): `Réservation`?
    override fun modifierUneReservation(id: Int, element: Réservation): `Réservation`?
    override fun effacerUneReservation(id: Int)



}