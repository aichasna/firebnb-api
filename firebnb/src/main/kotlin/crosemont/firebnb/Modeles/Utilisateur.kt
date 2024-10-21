package crosemont.firebnb.Modeles

data class Utilisateur(val id:Int,
                       val nom: String,
                       val prénom: String,
                       val email: String,
                       val motDePasse: String,
                       val téléphone: String,
                       val role :Role,
                       val scoreSatisfaction: Double = 0.0,
                       val dateCréation: String,
                       val sexe: String? = null,
                       val anneNaissance: Int? = null,
                       ){


    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
}