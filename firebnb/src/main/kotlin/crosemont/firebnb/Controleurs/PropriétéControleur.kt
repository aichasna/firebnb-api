package crosemont.firebnb.Controleurs

import crosemont.firebnb.Propriété
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/propriétés")
class PropriétéControleur {

    @GetMapping
    fun ObtenirPropriétés(): ResponseEntity<String>{
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping("/{id}")
    fun ObtenirPropriétéParId(@PathVariable id: Int): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping("/{id}/photos")
    fun ObtenirPhotosPropriété(@PathVariable id: Int): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping(params = ["type"])
    fun ObtenirPropriétéParType(@RequestParam type: String): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping(params = ["prixParNuit"])
    fun ObtenirPropriétéParPrix(@RequestParam prixParNuit: Double): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping(params = ["equipements"])
    fun ObtenirPropriétéParEquipements(@RequestParam equipements: String): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @GetMapping(params = ["disponible"])
    fun ObtenirPropriétéParDisponible(@RequestParam disponible: Boolean): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @PostMapping
    fun CréerPropriété(@RequestBody propriete: Propriété): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @PutMapping("/{id}")
    fun MajPropriété(@PathVariable id: Int, @RequestBody propriete: Propriété): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

    @DeleteMapping("/{id}")
    fun supprimerPropriété(@PathVariable id: Int): ResponseEntity<String> {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Ce point d'accès n'est pas encore implémenté.")
    }

}