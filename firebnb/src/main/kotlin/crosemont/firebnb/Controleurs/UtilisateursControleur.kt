package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Utilisateur

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Services.UtilisateurService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import java.time.LocalDate

@RestController
@RequestMapping("\${api.base-path:}")
@Tag(
    name = "Utilisateur",
    description = "Points d'accès aux ressources liées aux utilisateurs inscrits au service."
)
class UtilisateursController(val service: UtilisateurService) {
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
        value = ["/utilisateurs"],
        consumes = ["application/json"],
        produces = ["application/json"])
    fun creerUtilisateur(@RequestBody utilisateur: Utilisateur): ResponseEntity<Any> {
        val nouvelUtilisateur = service.ajouter(utilisateur)

        if (nouvelUtilisateur != null) {
            val uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(nouvelUtilisateur.id)
                .toUri()

            return ResponseEntity.created(uri).body(nouvelUtilisateur)
        }
        return ResponseEntity.badRequest().build()
    }

    /*fun creerUtilisateur(@RequestBody utilisateur : Utilisateur): ResponseEntity<Any> {
        val produitRetourné : MProduit
        return try {
            if(produit != null){
                produitRetourné = sProduit.enregistrerProduit(produit)
                ResponseEntity.status(HttpStatus.CREATED).body(`produitRetourné`)
            } else {
                throw IllegalArgumentException("Aucun produit donné")
            }
        }
        catch(e : Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.message.toString())
        }
    }*/

    @Operation(
        summary = "Obtenir un utilisateur par son id.",
        description = "Retourne les informations d'un utiliateur en le cherchant par son id.",
        operationId = "afficherUtilisateurParId",
        responses = [
            ApiResponse(responseCode = "200", description = "L'utilisateur a été trouvé."),
            ApiResponse(responseCode = "404", description = "L'utilisateur recherché n'existe pas dans le service.")
        ])
    @GetMapping(
        value = ["utilisateurs/{id}"],
        produces = ["application/json"])
    fun afficherUtilisateurParId(@PathVariable id: Int): Utilisateur = service.chercherParId(id) ?: throw RuntimeException("L'utilisateur $id n'existe pas.")
    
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
    fun obtenirUtilisateursParRole(@RequestParam role: String) = service.chercherTousParRole(role) //a refaire

    @Operation(
    summary = "Obtenir une liste de réservations par ID utilisateur.",
    description = "Retourne une liste de réservations en utilisant l'ID de l'utilisateur",
    operationId = "obtenirReservationsParUtilisateur",
    responses = [
        ApiResponse(responseCode = "200", description = "Les réservation ont été trouvée."),
        ApiResponse(responseCode = "404", description = "Les réservations ou l'utilisateur spécifié n'existe pas."),
        ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
    ])

    @GetMapping("/{id}/reservations")
    fun afficherReservationsParUtilisateurId(@PathVariable id: Int): ResponseEntity<List<Réservation>> {
        service.chercherReservationsParUtilisateur(id) ?: throw RuntimeException("L'utilisateur $id n' a pas de reservation.")
       return ResponseEntity.ok(service.chercherReservationsParUtilisateur(id))
    }

    @Operation(
    summary = "Obtenir une réservation spécifique par ID pour un utilisateur.",
    description = "Retourne une réservation spécifique en utilisant l'ID de l'utilisateur et l'ID de la réservation.",
    operationId = "obtenirReservationParUtilisateur",
    responses = [
        ApiResponse(responseCode = "200", description = "La réservation a été trouvée."),
        ApiResponse(responseCode = "404", description = "La réservation ou l'utilisateur spécifié n'existe pas."),
        ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
    ])

    @GetMapping("/{Id}/reservation/{reservationId}")
    fun afficherReservationParId(@PathVariable id: Int, @PathVariable reservationId: Int): ResponseEntity<Réservation> {
        val reservation = service.chercherUneReservationParUtilisateur(id, reservationId) ?: throw RuntimeException("La reservation $reservationId ou l'utilisateur $id n'existe pas.")
        return ResponseEntity.ok(reservation)
    }
    @Operation(
        summary = "Modifier un compte utilisateur.",
        description = "Modifie les informations du compte utilisateur.",
        operationId = "maj",
        responses = [
            ApiResponse(responseCode = "200", description = "Les informations de l'utilisateur ont été mises à jour."),
            ApiResponse(responseCode = "404", description = "L'utilisateur n'existait pas"),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
            ApiResponse(responseCode = "401", description = "L'utilisateur voulant effectuer l'opération n'est pas correctement authentifié."),
            ApiResponse(responseCode = "403", description = "L'utilisateur voulant effectuer l'opération n'a pas les droits nécessaires."),
        ])
    @PutMapping(
        value = ["/utilisateur/{id}"],
        consumes = ["application/json"],
        produces = ["application/json"])
    fun modifierUtilisateur(@PathVariable id: Int,@RequestBody utilisateur: Utilisateur): ResponseEntity<String> {
        try {
            service.modifier(id, utilisateur)
            return ResponseEntity.ok("Les informations de l'utilisateur ont été mises à jour.")
        } catch (e: RuntimeException) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.message)
        }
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



