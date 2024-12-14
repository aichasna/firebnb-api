package crosemont.firebnb.Controleurs

import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Propriété
import crosemont.firebnb.Services.PropriétéService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import java.time.LocalDate
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.security.access.prepost.PreAuthorize

@RestController
@RequestMapping("\${api.base-path:}")
@Tag(
    name = "Propriété",
    description = "Points d'accès pour gérer les propriétés dans le service."
)
class PropriétéControleur(private val service: PropriétéService) {

    @Operation(
        summary = "Obtenir la liste des propriétés.",
        description = "Retourne toutes les propriétés disponibles à la location.",
        operationId = "obtenirProprietes",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés retournée."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés"], produces = ["application/json"])
    fun ObtenirPropriétés(): ResponseEntity<List<Propriété>> {
        return ResponseEntity.ok(service.chercherToutesLesPropriétés())
    }

    @Operation(
        summary = "Obtenir une propriété par ID.",
        description = "Retourne les informations d'une propriété spécifique par son ID.",
        operationId = "obtenirProprieteParId",
        responses = [
            ApiResponse(responseCode = "200", description = "La propriété a été trouvée."),
            ApiResponse(responseCode = "404", description = "La propriété n'existe pas."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés/{id}"], produces = ["application/json"])
    fun ObtenirPropriétéParId(@PathVariable id: Int): ResponseEntity<Propriété> {
        return ResponseEntity.ok(service.chercherPropriétéParId(id))
    }

    @Operation(
        summary = "Filtrer les propriétés par prix par nuit.",
        description = "Retourne les propriétés dont le prix par nuit est inférieur ou égal à la valeur spécifiée.",
        operationId = "obtenirProprietesParPrix",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés filtrée par prix."),
            ApiResponse(responseCode = "400", description = "Requête mal formulée."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés"], params = ["prixParNuit"], produces = ["application/json"])
    fun ObtenirPropriétéParPrix(@RequestParam prixParNuit: Double): ResponseEntity<List<Propriété>> {
        val proprietes = service.chercherPropriétéParPrix(prixParNuit)
        return ResponseEntity.ok(proprietes)
    }

    @Operation(
        summary = "Filtrer les propriétés par équipements.",
        description = "Retourne les propriétés contenant des équipements spécifiques.",
        operationId = "obtenirProprietesParEquipements",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés avec les équipements spécifiés."),
            ApiResponse(responseCode = "404", description = "Aucune propriété trouvée avec ces équipements."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés"], params = ["equipements"], produces = ["application/json"])
    fun ObtenirPropriétésParEquipements(@RequestParam equipements: String): ResponseEntity<List<Propriété>> {
        val proprietes = service.chercherPropriétéParÉquipements(equipements)
        return ResponseEntity.ok(proprietes)
    }

    @Operation(
        summary = "Filtrer les propriétés par disponibilité.",
        description = "Retourne les propriétés disponibles entre les dates spécifiées.",
        operationId = "obtenirProprietesParDisponibilites",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés disponibles."),
            ApiResponse(responseCode = "404", description = "Aucune propriété trouvée pour cette période."),
            ApiResponse(responseCode = "400", description = "Requête mal formulée."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés"], params = ["dateDebut", "dateFin"], produces = ["application/json"])
    fun ObtenirPropriétésParDisponibilites(
        @RequestParam dateDebut: LocalDate,
        @RequestParam dateFin: LocalDate
    ): ResponseEntity<List<Propriété>> {
        val propriétés = service.chercherDisponibilitésParPropriété(dateDebut, dateFin)
        return ResponseEntity.ok(propriétés)
    }

    @Operation(
        summary = "Rechercher des propriétés par critères",
        description = "Permet de rechercher des propriétés en fonction de la capacité maximale, du prix, de l'adresse et des dates de disponibilités.",
        operationId = "chercherPropriétésParCritères",
        responses = [
            ApiResponse(responseCode = "200", description = "Les propriétés correspondant aux critères ont été retournées."),
            ApiResponse(responseCode = "404", description = "Aucune propriété trouvée avec les critères spécifiés."),
            ApiResponse(responseCode = "400", description = "Les critères de recherche sont invalides."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à accéder à cette ressource.")
        ]
    )
    @GetMapping(value = ["/propriétés/recherche"], produces = ["application/json"])
    fun chercherPropriétésParCritères(
        @RequestParam(required = false) capacitéMax: Int?,
        @RequestParam(required = false) prixParNuit: Double?,
        @RequestParam(required = false) adresse: String?,
        @RequestParam(required = false) dateDebut: LocalDate?,
        @RequestParam(required = false) dateFin: LocalDate?
    ): ResponseEntity<List<Propriété>> {
        val résultats = service.chercherPropriétésParCritères(capacitéMax, prixParNuit, adresse, dateDebut, dateFin)
        return ResponseEntity.ok(résultats)
    }


    @Operation(
        summary = "Créer une nouvelle propriété.",
        description = "Ajoute une nouvelle propriété dans le système.",
        operationId = "creerPropriete",
        responses = [
            ApiResponse(responseCode = "201", description = "Propriété créée avec succès."),
            ApiResponse(responseCode = "400", description = "Requête mal formulée."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à effectuer cette action.")
        ]
    )
    @PostMapping(value = ["/propriétés"], consumes = ["application/json"], produces = ["application/json"])
    fun CreerPropriete(@RequestBody propriete: Propriété): ResponseEntity<Propriété> {
        val nouvellePropriete = service.ajouterPropriété(propriete)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvellePropriete)
    }

    @Operation(
        summary = "Mettre à jour une propriété existante.",
        description = "Modifie les informations d'une propriété existante.",
        operationId = "majPropriete",
        responses = [
            ApiResponse(responseCode = "200", description = "Propriété mise à jour avec succès."),
            ApiResponse(responseCode = "404", description = "Propriété introuvable."),
            ApiResponse(responseCode = "400", description = "Requête mal formulée."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à effectuer cette action.")
        ]
    )
    @PutMapping(value = ["/propriétés/{id}"], consumes = ["application/json"], produces = ["application/json"])
    fun MajPropriete(@PathVariable id: Int, @RequestBody propriete: Propriété): ResponseEntity<Propriété> {
        return ResponseEntity.ok(service.modifierPropriété(id, propriete))
    }

    @Operation(
        summary = "Supprimer une propriété.",
        description = "Supprime une propriété existante par son ID.",
        operationId = "supprimerPropriete",
        responses = [
            ApiResponse(responseCode = "204", description = "Propriété supprimée avec succès."),
            ApiResponse(responseCode = "404", description = "Propriété introuvable."),
            ApiResponse(responseCode = "401", description = "Non authentifié."),
            ApiResponse(responseCode = "403", description = "Non autorisé à effectuer cette action.")
        ]
    )
    @DeleteMapping(value = ["/propriétés/{id}"], produces = ["application/json"])
    fun SupprimerPropriete(@PathVariable id: Int): ResponseEntity<Void> {
        service.effacerPropriété(id)
        return ResponseEntity.noContent().build()
    }
}
