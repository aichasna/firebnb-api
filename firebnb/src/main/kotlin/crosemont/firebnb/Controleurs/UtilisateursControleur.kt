package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Services.UtilisateursService
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import java.time.LocalDate

@RestController
@RequestMapping("\${api.base-path:}")`
@Tag(
    name = "Utilisateur",
    description = "Points d'accès aux ressources liées aux utilisateurs inscrits au service."
)
class UtilisateursController(val service: UtilisateursService) {
    @Operation(
        summary = "Obtenir la liste des utilisateurs.",
        description = "Retourne la liste de tous les utilisateurs inscrits au service.",
        operationId = "obtenirUtilisateurs",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste des utilisateurs, potentiellement vide, a été retournée."),
        ])
    @GetMapping(
        value = ["/utilisateurs"],
        produces = ["application/json"])
    fun obtenirUtilisateurs() = service.chercherTous()

    @Operation(
        summary = "Inscrire un utilisateur.",
        description = "Inscrit un utilisateur au service.",
        operationId = "creerUtilisateur",
        responses = [
            ApiResponse(responseCode = "201", description = "L'utilisateur a été ajouté."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
            ApiResponse(responseCode = "409", description = "L'utilisateur est déjà inscrit au service.")
        ])
    @PostMapping(
        value = ["/"],
        consumes = ["application/json"],
        produces = ["application/json"])
    fun creerUtilisateur(@RequestBody utilisateur: Utilisateur): ResponseEntity<Utilisateur> {
        val nouvelUtilisateur = service.ajouter(Utilisateur)

        if (nouveauRnouvelUtilisateur != null) {
            val uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{code}")
                .buildAndExpand(nouvelUtilisateur.id)
                .toUri()

            return ResponseEntity.created(uri).body(nouvelUtilisateur)
        }
        return ResponseEntity.badRequest().build()
    }

    @Operation(
        summary = "Obtenir un utilisateur par son id.",
        description = "Retourne les informations d'un utiliateur en le cherchant par son id.",
        operationId = "afficherUtilisateurParId",
        responses = [
            ApiResponse(responseCode = "200", description = "L'utilisateur a été trouvé."),
            ApiResponse(responseCode = "404", description = "L'utilisateur recherché n'existe pas dans le service.")
        ])
    @GetMapping(
        value = ["/{id}"],
        produces = ["application/json"])
    fun afficherUtilisateurParId(@PathVariable id: Int): ResponseEntity<String>  = service.chercherParId(id) ?: throw RessourceInexistanteException("L'utilisateur $id n'existe pas.")
    
    @Operation(
        summary = "Obtenir la liste des utilisateurs par role.",
        description = "Retourne la liste de tous les utilisateurs qui ont le même rôle.",
        operationId = "obtenirUtilisateursParRole",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste des utilisateurs, potentiellement vide, a été retournée."),
        ])
    @GetMapping(
        value = ["/utilisateurs"],
        params = ["role"],
        produces = ["application/json"])
    fun obtenirUtilisateursParRole() = service.chercherTousParRole()

    @GetMapping("/{id}/reservations")
    fun afficherReservationsParUtilisateurId(@PathVariable id: Int): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Retourne les réservations d’un utilisateur donné (vide)
    }

    @GetMapping("/{Id}/reservation/{reservationId}")
    fun afficherReservationParId(@PathVariable id: Int, @PathVariable reservationId: Long): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Retourne une réservation spécifique pour un utilisateur donné (vide)
    }

    @PutMapping("/{id}")
    fun modifierUtilisateur(@PathVariable id: Int): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
        // Code pour modifier un utilisateur (vide)
    }

    @Operation(
        summary = "supprimer un utilisateur.",
        description = "supprimer un utilisateur du service.",
        operationId = "supprimerUtilisateur",
        responses = [
            ApiResponse(responseCode = "204", description = "La suppression de l'utilisateur a été effectuée."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
            ApiResponse(responseCode = "401", description = "L'utilisateur voulant effectuer l'opération n'est pas correctement authentifié."),
            ApiResponse(responseCode = "403", description = "L'utilisateur voulant effectuer l'opération n'a pas les droits nécessaires."),
            ApiResponse(responseCode = "404", description = "ce compte n'est pas inscrit au service."),
        ])

    @DeleteMapping(
        value = ["/utilisateur/{id}"]
    )
    fun supprimerUtilisateur(@PathVariable id: Int): ResponseEntity<Void> {
        service.effacer(id)
        return ResponseEntity.noContent().build()
    }
}



