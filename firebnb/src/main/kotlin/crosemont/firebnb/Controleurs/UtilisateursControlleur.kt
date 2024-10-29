package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Utilisateur

import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/utilisateurs")
class UtilisateursController {
    @GetMapping
    fun obtenir_Utilisateurs() = listOf(
        Utilisateur(
            id = 1,
            nom = "Ben Othman",
            prénom = "Selim",
            email  = "selim@gmail.com",
            motDePasse="ABC123",
            téléphone = "514-312-7786",
            role = Utilisateur.Role.LOCATAIRE,
            scoreSatisfaction = 0.0,
            anneNaissance = 2002,
            sexe = "Homme",
            dateCréation = "2024-08-25"
        ),
        Utilisateur(
            id = 2,
            nom = "Barbier",
            prénom = "josephine",
            email = "josephine@gmail.com",
            motDePasse="jojo112",
            téléphone = "514-332-4733",
            role = Utilisateur.Role.PROPRIÉTAIRE,
            scoreSatisfaction = 2.0,
            anneNaissance = 2002,
            sexe = "Femme",
            dateCréation = "2024-02-02"

            
        ),
        Utilisateur(
            id = 3,
            nom = "Tramblay",
            prénom = "Bob",
            email = "bob@gmail.com",
            motDePasse= "bobby2020",
            téléphone = "514-114-4563",
            role = Utilisateur.Role.PROPRIÉTAIRE,
            scoreSatisfaction = 4.0,
            anneNaissance = 1999,
            sexe = "Homme",
            dateCréation = "2023-04-05"
        )
    )

    @PostMapping("/creer")
    fun creerUtilisateur() {
        // Code pour créer un utilisateur (vide)
    }

    @GetMapping("/{id}")
    fun afficherUtilisateurParId(@PathVariable id: Long) {
        // Retourne un utilisateur par ID (vide)
    }

    @GetMapping("/{id}/reservations")
    fun afficherReservationsParUtilisateurId(@PathVariable id: Long) {
        // Retourne les réservations d’un utilisateur donné (vide)
    }

    @GetMapping("/{userId}/reservation/{reservationId}")
    fun afficherReservationParId(@PathVariable userId: Long, @PathVariable reservationId: Long) {
        // Retourne une réservation spécifique pour un utilisateur donné (vide)
    }

    @PutMapping("/{id}/modifier")
    fun modifierUtilisateur(@PathVariable id: Long) {
        // Code pour modifier un utilisateur (vide)
    }

    @DeleteMapping("/{id}")
    fun supprimerUtilisateur(@PathVariable id: Long) {
        // Code pour supprimer un utilisateur par ID (vide)
    }
}



