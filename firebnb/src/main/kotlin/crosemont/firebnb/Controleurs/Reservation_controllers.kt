package crosemont.firebnb.Controleurs


import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Services.ReservationService



import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/Reservation")
class Reservation_controllers (private val reservationServices: ReservationService) {

    @GetMapping
    fun obtenirReservation() : ResponseEntity<List<`Réservation`>> =
        ResponseEntity.ok(reservationServices.obtenirReservation())

       

    @GetMapping("/{id}")
    fun afficherRéservationParID(@PathVariable id: Int): ResponseEntity<`Réservation`> = ResponseEntity.ok(reservationServices.obtenirReservationParId(id))


    @PostMapping
    fun creerUneRéservation(@RequestBody reservation: Réservation): Réservation {
        return reservationServices.ajouterUneReservation(reservation)
    }

    @PutMapping("/{id}")
    fun modifierUneReservation(@PathVariable id: Int, @RequestBody reservation: Réservation): Réservation {
        return reservationServices.modifierUneReservation(id, reservation)
    }


        
    

    /*

    @GetMapping(" /Réservation/{status}")
    fun afficherRéservationParStatus() {

   // fun afficherRéservationParStatus(@PathVariable status : Status) {

        // vide
   // }

    

    @PutMapping("/Réservation/{id}")
    fun modifierUneRéservation(@PathVariable id: Int) {
        // vide
    }

    @DeleteMapping("/Réservation/{id}")
    fun supprimerUneRéservation(@PathVariable id: Int) {
        // vide
    }

}
    */
}

