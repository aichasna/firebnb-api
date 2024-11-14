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
    
    @DeleteMapping("/{id}")
    fun supprimerReservation(@PathVariable id: Int) {
        reservationServices.supprimerReservation(id)
    }

        
    
   
    @GetMapping("/Réservation/{status}")
    fun afficherRéservationParStatus(@PathVariable status: Réservation.Status): ResponseEntity<List<Réservation>> {
    val reservations = reservationServices.obtenirReservationsParStatus(status)
    return ResponseEntity.ok(reservations)
}


    

}