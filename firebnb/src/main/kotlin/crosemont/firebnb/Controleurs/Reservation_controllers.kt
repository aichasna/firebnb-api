package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Services.ReservationService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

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
    fun obtenirReservation(): ResponseEntity<List<`Réservation`>> =
        ResponseEntity.ok(reservationServices.obtenirReservation())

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
    fun afficherRéservationParID(@PathVariable id: Int): ResponseEntity<`Réservation`> =
        ResponseEntity.ok(reservationServices.obtenirReservationParId(id))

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
    fun creerUneRéservation(@RequestBody reservation: Réservation): Réservation {
        return reservationServices.ajouterUneReservation(reservation)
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
    fun modifierUneReservation(@PathVariable id: Int, @RequestBody reservation: Réservation): Réservation {
        return reservationServices.modifierUneReservation(id, reservation)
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
    fun supprimerReservation(@PathVariable id: Int) {
        reservationServices.supprimerReservation(id)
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
    fun afficherRéservationParStatus(@PathVariable status: String): ResponseEntity<List<Réservation>> {
        val reservations = reservationServices.obtenirReservationsParStatus(status)
        return ResponseEntity.ok(reservations)
    }
}
