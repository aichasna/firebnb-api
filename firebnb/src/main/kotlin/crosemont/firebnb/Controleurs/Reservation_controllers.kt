package crosemont.firebnb.Controleurs


import crosemont.firebnb.Modeles.Réservation



import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/réservation")

class Reservation_controllers {
    @GetMapping
    fun obtenir_Réservation() =

    @GetMapping(" /Réservation/{id}")
   // fun afficherRéservationParID(@PathVariable id: Int) {
        // vide
    }

    @GetMapping(" /Réservation/{status}")
    fun afficherRéservationParStatus() {

   // fun afficherRéservationParStatus(@PathVariable status : Status) {

        // vide
   // }

    @PostMapping("/Réservation/")
    fun creerUneRéservation(@PathVariable id: Int) {
        // vide
    }

    @PutMapping("/Réservation/{id}")
    fun modifierUneRéservation(@PathVariable id: Int) {
        // vide
    }

    @DeleteMapping("/Réservation/{id}")
    fun supprimerUneRéservation(@PathVariable id: Int) {
        // vide
    }

}

