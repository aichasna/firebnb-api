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
                        val anneeNaissance: Int?,
                        val sexe: Sexe,
                        val dateCréation: LocalDate
){

    enum class Role{ LOCATAIRE, PROPRIÉTAIRE }
    enum class Sexe{ HOMME, FEMME, AUTRE}
}



