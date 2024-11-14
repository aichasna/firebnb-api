package crosemont.firebnb.DAO

interface DAO<T> {
    fun chercherTous() : List<T>
    fun chercherParID(id: Int): T?
    fun creerUneReservation(element: T): T?
    fun modifierUneReservation(id: Int, element: T): T?
    fun effacerUneReservation(id: Int)
   
}