package crosemont.firebnb.Modeles

import java.time.LocalDate

data class Utilisateur(val id:Int,
                        val nom: String,
                        val prénom: String,
                        val email: String,
                        val motDePasse: String,
                        val téléphone: String,
                        val role: Role,
                        val scoreSatisfaction: Double = 0.0,
                        val anneNaissance: Int?,
                        val sexe: String?,
                        val dateCréation: String
){

    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
}