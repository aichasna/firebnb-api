package crosemont.firebnb.Modèles

data class Utilisateur(val id:Int,
                       val nom: String,
                       val prénom: String,
                       val email: String,
                       val motDePasse: String,
                       val téléphone: String,
                       val role: Role,
                       val scoreSatisfaction: Double = 0,
                       val anneNaissance?: Int,
                       val sexe: String?,
                       val dateCréation: Date
                       ){

    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
}