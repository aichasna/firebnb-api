package crosemont.firebnb.Modeles

import java.time.LocalDate

data class Utilisateur(val id:Int,
                       val nom: String,
                       val prénom: String,
                       val email: String,
                       val motDePasse: String,
                       val téléphone: String,
                       val role: Role,
                       val dateCréation: LocalDate,
                       val scoreSatisfaction: Double? = null,
                       val avis: List<String>?,
                       val sexe: String? = null,
                       val anneNaissance: Int? = null,
){

    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
}