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
    /*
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
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.of(2024, 8,25)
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
            sexe = Utilisateur.Sexe.FEMME,
            dateCréation = LocalDate.of(2024, 8,25, )

            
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
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.of(2024, 8,25, )
        )
    )*/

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
    fun afficherReservationsParUtilisateurId(@PathVariable id: Int): ResponseEntity<Reservation> {
        service.chercherReservationsParUtilisateur(id) ?: throw RessourceInexistanteException("L'utilisateur $id n' a pas de reservation.")
       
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
    fun afficherReservationParId(@PathVariable id: Int, @PathVariable reservationId: Long): ResponseEntity<Reservation> { 
        service.chercherUneReservationParUtilisateur(id , reservationId) ?: throw RessourceInexistanteException("La reservation $reservationId ou l'utilisateur $id n'existe pas.")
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
    fun modifierUtilisateur(@PathVariable id: Int@RequestBody utilisateur: Utilisateur): ResponseEntity<String> {
        try {
            service.modifier(id, utilisateur)
            return ResponseEntity.ok("Les informations de l'utilisateur ont été mises à jour.")
        } catch (e: RessourceInexistanteException) {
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



