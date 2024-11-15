package crosemont.firebnb.Controleurs

import crosemont.firebnb.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Propriété
import crosemont.firebnb.Services.PropriétéService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import java.time.LocalDate
import io.swagger.v3.oas.annotations.tags.Tag

@RestController
@RequestMapping("\${api.base-path:}")
class PropriétéControleur(private val service: PropriétéService) {

    @Operation(
        summary = "Obtenir la liste des propriétés.",
        description = "Retourne la liste de toutes les propriétés disponibles à la location.",
        operationId = "obtenirProprietes",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste de propriétés a été retournée."),
        ])
    @GetMapping(value = ["/propriétés"], produces = ["application/json"])
    fun ObtenirPropriétés(): ResponseEntity<List<Propriété>>{
        val proprietes = service.chercherToutesLesPropriétés()
        return if (proprietes.isNotEmpty()) {
            ResponseEntity.ok(proprietes)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyList())
        }
    }

    @Operation(
        summary = "Obtenir une propriété par son ID.",
        description = "Retourne les informations d'une propriété en la cherchant par son ID.",
        operationId = "afficherProprieteParId",
        responses = [
            ApiResponse(responseCode = "200", description = "La propriété a été trouvée."),
            ApiResponse(responseCode = "404", description = "La propriété recherchée n'existe pas.")
        ])
    @GetMapping(value = ["/propriétés/{id}"], produces = ["application/json"])
    fun ObtenirPropriétéParId(@PathVariable id: Int): ResponseEntity<Propriété> {
        val propriete = service.chercherPropriétéParId(id)
        return propriete?.let {
            ResponseEntity.ok(it)
        } ?: ResponseEntity.status(HttpStatus.NOT_FOUND).body(null)
    }

    /*
    @Operation(
        summary = "Obtenir des propriétés par type.",
        description = "Retourne les propriétés disponibles filtrées par type.",
        operationId = "obtenirProprietesParType",
        responses = [
            ApiResponse(responseCode = "200", description = "Une liste de propriétés a été retournée."),
        ])
    @GetMapping(value = ["/"], params = ["type"], produces = ["application/json"])
    fun ObtenirPropriétéParType(@RequestParam type: String): ResponseEntity<List<Propriété>> {
        val proprietes = service.chercherPropriétésParType(type)
        return if (proprietes.isNotEmpty()) {
            ResponseEntity.ok(proprietes)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyList())
        }
    }
    */

    @Operation(
        summary = "Obtenir des propriétés par prix par nuit.",
        description = "Retourne des propriétés filtrées par prix par nuit.",
        operationId = "obtenirProprietesParPrix",
        responses = [
            ApiResponse(responseCode = "200", description = "Les propriétés ont été filtrées par prix.")
        ])
    @GetMapping(value = ["/propriétés"], params = ["prixParNuit"], produces = ["application/json"])
    fun ObtenirPropriétéParPrix(@RequestParam prixParNuit: Double): ResponseEntity<List<Propriété>> {
        val proprietes = service.chercherPropriétéParPrix(prixParNuit)
        return if (proprietes.isNotEmpty()) {
            ResponseEntity.ok(proprietes)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyList())
        }
    }

    @Operation(
        summary = "Obtenir les propriétés par équipements.",
        description = "Retourne les propriétés qui contiennent des équipements spécifiques.",
        operationId = "obtenirPropriétésParEquipements",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés avec les équipements spécifiés."),
            ApiResponse(responseCode = "404", description = "Aucune propriété trouvée avec les équipements spécifiés."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée.")
        ]
    )
    @GetMapping(value = ["/propriétés"], params = ["equipements"], produces = ["application/json"])
    fun obtenirPropriétésParEquipements(@RequestParam equipements: String): ResponseEntity<List<Propriété>> {
        val proprietes = service.chercherPropriétéParÉquipements(equipements)
        return if (proprietes.isNotEmpty()) {
            ResponseEntity.ok(proprietes)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyList())
        }
    }

    @Operation(
        summary = "Obtenir les propriétés par disponibilité.",
        description = "Retourne les propriétés disponibles à la réservation.",
        operationId = "obtenirPropriétésParDisponible",
        responses = [
            ApiResponse(responseCode = "200", description = "Liste des propriétés disponibles."),
            ApiResponse(responseCode = "404", description = "Aucune propriété trouvée avec la disponibilité spécifiée."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée.")
        ]
    )
    @GetMapping( value = ["/propriétés"], params = ["dateDebut", "dateFin"], produces = ["application/json"])
    fun obtenirPropriétésParDisponibilités(@RequestParam dateDebut: LocalDate, @RequestParam dateFin: LocalDate): ResponseEntity<List<Propriété>> {
        val propriétés = service.chercherDisponibilitésParPropriété(dateDebut, dateFin)
        return if (propriétés.isNotEmpty()) {
            ResponseEntity.ok(propriétés)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyList())
        }
    }


    @Operation(
        summary = "Créer une nouvelle propriété.",
        description = "Crée une nouvelle propriété dans le système.",
        operationId = "creerPropriete",
        responses = [
            ApiResponse(responseCode = "201", description = "La propriété a été créée."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée."),
        ])
    @PostMapping(value= ["/propriétés"], consumes = ["application/json"], produces = ["application/json"])
    fun CréerPropriété(@RequestBody propriete: Propriété): ResponseEntity<Propriété> {
        val nouvellePropriete = service.ajouterPropriété(propriete)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvellePropriete)
    }

    @Operation(
        summary = "Mettre à jour une propriété existante.",
        description = "Met à jour les informations d'une propriété selon son ID.",
        operationId = "majPropriete",
        responses = [
            ApiResponse(responseCode = "200", description = "Les informations de la propriété ont été mises à jour."),
            ApiResponse(responseCode = "404", description = "La propriété n'existe pas."),
            ApiResponse(responseCode = "400", description = "La requête est mal formulée.")
        ])
    @PutMapping(value = ["/propriétés/{id}"], consumes = ["application/json"], produces = ["application/json"])
    fun MajPropriété(@PathVariable id: Int, @RequestBody propriete: Propriété): ResponseEntity<Propriété> {
        val proprieteMaj = service.modifierPropriété(id, propriete)
        return if (proprieteMaj != null) {
            ResponseEntity.ok(proprieteMaj)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @Operation(
        summary = "Supprimer une propriété.",
        description = "Supprime une propriété en utilisant son ID.",
        operationId = "supprimerPropriete",
        responses = [
            ApiResponse(responseCode = "204", description = "La propriété a été supprimée."),
            ApiResponse(responseCode = "404", description = "La propriété n'existe pas.")
        ])
    @DeleteMapping(value = ["/propriétés/{id}"], produces = ["application/json"])
    fun supprimerPropriété(@PathVariable id: Int): ResponseEntity<Void> {
        return try {
            service.effacerPropriété(id)
            ResponseEntity.noContent().build()
        } catch (e: RessourceInexistanteException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

}