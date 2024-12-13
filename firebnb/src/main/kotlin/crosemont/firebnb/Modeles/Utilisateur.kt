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
    init {
        if (email.isBlank()) {
            throw IllegalArgumentException("L'email ne peut pas être vide.")
        }

        if (prénom.length < 3) {
            throw IllegalArgumentException("Le prénom doit contenir au moins 3 caractères.")
        }

        if (anneeNaissance != null && LocalDate.now().year < anneeNaissance) {
            throw IllegalArgumentException("La date de naissance ne peut pas être dans le futur.")
        }

        if (dateCréation.isAfter(LocalDate.now())) {
            throw IllegalArgumentException("La date de création ne peut pas être dans le futur.")
        }

        if (scoreSatisfaction < 0 || scoreSatisfaction > 5) {
            throw IllegalArgumentException("Le score de satisfaction doit être compris entre 0 et 5.")
        }
        
        if (!Sexe.values().contains(sexe)) {
            throw IllegalArgumentException("Le sexe spécifié n'est pas valide.")
        }
    }
}


