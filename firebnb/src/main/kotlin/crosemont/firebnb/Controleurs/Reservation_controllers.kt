package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Services.ReservationService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt

@RestController
@RequestMapping("/Reservation")
@Tag(
    name = "Réservations",
    description = "Points d'accès pour gérer les réservations dans le service FireBnB."
)
class Reservation_controllers(private val reservationServices: ReservationService) {

    @Operation(
        summary = "Obtenir toutes les réservations.",
        description = "Retourne une liste de toutes les réservations enregistrées.",
        operationId = "obtenirReservation",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste des réservations a été retournée.")
        ]
    )
    @GetMapping
fun obtenirReservations(@AuthenticationPrincipal jeton: Jwt): ResponseEntity<List<Réservation>> {
    // Déléguer au service pour gérer la logique métier et l'autorisation
    val reservations = reservationServices.obtenirReservations(jeton)
    return ResponseEntity.ok(reservations)
}


    @Operation(
        summary = "Obtenir une réservation par ID.",
        description = "Retourne les détails d'une réservation spécifique en fonction de son ID.",
        operationId = "afficherRéservationParID",
        responses = [
            ApiResponse(responseCode = "200", description = "La réservation a été trouvée."),
            ApiResponse(responseCode = "404", description = "La réservation spécifiée n'existe pas.")
        ]
    )
    @GetMapping("/{id}")
    fun afficherRéservationParID(
        @PathVariable id: Int,
        @AuthenticationPrincipal jeton: Jwt
    ): ResponseEntity<Réservation> {
        val reservation = reservationServices.obtenirReservationParId(id, jeton)
        return ResponseEntity.ok(reservation)
    }

    @Operation(
        summary = "Créer une nouvelle réservation.",
        description = "Ajoute une nouvelle réservation au service FireBnB.",
        operationId = "creerUneRéservation",
        responses = [
            ApiResponse(responseCode = "201", description = "La réservation a été créée."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée.")
        ]
    )
    @PostMapping
    fun ajouterUneReservation(
    @RequestBody reservation: Réservation,
    @AuthenticationPrincipal jeton: Jwt
): ResponseEntity<Réservation> {
    val nouvelleReservation = reservationServices.ajouterUneReservation(reservation, jeton)
    val uri = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(nouvelleReservation.id)
        .toUri()

    return ResponseEntity.created(uri).body(nouvelleReservation)
}

    @Operation(
        summary = "Modifier une réservation existante.",
        description = "Met à jour une réservation en fonction de son ID.",
        operationId = "modifierUneReservation",
        responses = [
            ApiResponse(responseCode = "200", description = "La réservation a été modifiée."),
            ApiResponse(responseCode = "404", description = "La réservation spécifiée n'existe pas.")
        ]
    )
    @PutMapping("/{id}")
    fun modifierUneReservation(
    @PathVariable id: Int,
    @RequestBody reservation: Réservation,
    @AuthenticationPrincipal jeton: Jwt
): ResponseEntity<Réservation> {
    val reservationModifiee = reservationServices.modifierUneReservation(id, reservation, jeton)
    return ResponseEntity.ok(reservationModifiee)
}

    @Operation(
        summary = "Supprimer une réservation.",
        description = "Supprime une réservation en fonction de son ID.",
        operationId = "supprimerReservation",
        responses = [
            ApiResponse(responseCode = "204", description = "La réservation a été supprimée."),
            ApiResponse(responseCode = "404", description = "La réservation spécifiée n'existe pas.")
        ]
    )
    @DeleteMapping("/{id}")
    fun supprimerReservation(
    @PathVariable id: Int,
    @AuthenticationPrincipal jeton: Jwt
): ResponseEntity<Void> {
    reservationServices.supprimerReservation(id, jeton)
    return ResponseEntity.noContent().build()
}

    @Operation(
        summary = "Obtenir des réservations par statut.",
        description = "Retourne une liste des réservations ayant un statut spécifique.",
        operationId = "afficherRéservationParStatus",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste des réservations a été retournée."),
            ApiResponse(responseCode = "404", description = "Aucune réservation avec le statut spécifié n'a été trouvée.")
        ]
    )
    @GetMapping("/status/{status}")
    fun afficherRéservationParStatus(
        @PathVariable status: String,
        @AuthenticationPrincipal jeton: Jwt
    ): ResponseEntity<List<Réservation>> {
        val reservations = reservationServices.obtenirReservationsParStatus(status, jeton)
        return ResponseEntity.ok(reservations)
    }
}
