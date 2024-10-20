package crosemont.firebnb.Modèles

data class Utilisateur(val id:Int,
                       val nom: String,
                       val prénom: String,
                       val email: String,
                       val motDePasse: String,
                       val téléphone: String? = null,
                       val role: Role){

    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
}