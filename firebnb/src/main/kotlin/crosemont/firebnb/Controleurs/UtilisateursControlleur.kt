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

    @PostMapping("/")
    fun creerUtilisateur() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Code pour créer un utilisateur (vide)
    }

    @GetMapping("/{id}")
    fun afficherUtilisateurParId(@PathVariable id: Long) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Retourne un utilisateur par ID (vide)
    }
    @GetMapping(params = ["role"])
    fun obtenirUtilisateursParRole(@RequestParam role: Double): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping("/{id}/reservations")
    fun afficherReservationsParUtilisateurId(@PathVariable id: Long) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Retourne les réservations d’un utilisateur donné (vide)
    }

    @GetMapping("/{userId}/reservation/{reservationId}")
    fun afficherReservationParId(@PathVariable userId: Long, @PathVariable reservationId: Long) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Retourne une réservation spécifique pour un utilisateur donné (vide)
    }

    @PutMapping("/{id}/")
    fun modifierUtilisateur(@PathVariable id: Long) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Code pour modifier un utilisateur (vide)
    }

    @DeleteMapping("/{id}")
    fun supprimerUtilisateur(@PathVariable id: Long) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Code pour supprimer un utilisateur par ID (vide)
    }
}



