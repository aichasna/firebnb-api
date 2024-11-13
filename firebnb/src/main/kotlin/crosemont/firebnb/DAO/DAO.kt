package crosemont.firebnb.DAO

interface DAO<T> {
    fun chercherTous() : List<T>
    fun chercherParID(id: Int): T?
    fun creerUneReservation(element: T): T?
    fun modifier(id: Int, element: T): T?
    //fun effacer(id: String)

}