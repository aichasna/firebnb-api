package crosemont.firebnb.DAO

interface DAO<T> {
    fun chercherTous() : List<T>
    fun chercherParID(id: Int): T?
    //fun ajouter(element: T): T?
    //fun modifier(id: String, element: T): T?
    //fun effacer(id: String)

}