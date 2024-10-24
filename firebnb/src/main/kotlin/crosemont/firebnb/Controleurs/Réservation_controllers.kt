package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modèles.Réservation

import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/réservation")
class Réservation_Controllers {
    @GetMapping
    fun obtenir_Réservation() = listOf(
        Réservation(
        reservation_id: 1,
        date_arrivé: "2024-10-01",
        date_sortie: "2024-10-05",
        dateReservation: "2024-09-20",
        propriété: "Maison"
        titre : "boaboa",
        addresse: "1050 Rue clarck",
        Photo: "png_001"
        prix : "650"
        ),
        Réservation(
        reservation_id: 2,
        date_arrivé: "2024-10-10",
        date_sortie: "2024-10-20",
        dateReservation: "2024-09-25",
        propriété: "Bungalow"
        titre : "rêve",
        addresse: "2020 Rue papineau",
        Photo: "png_002"
        prix : "1050"

        )
    )


    @GetMapping(" /Réservation/{id}")
    fun afficherRéservationParID(@PathVariable id: Int) {
        // vide
    }

    @GetMapping(" /Réservation/{status}")
    fun afficherRéservationParStatus(@PathVariable status : Status) {
        // vide
    }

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
