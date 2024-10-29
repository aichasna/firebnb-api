package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

@RestController
@RequestMapping("/réservations")
class RéservationControleur {

    val utilisateur1 = Utilisateur(1, "Doe", "John", "johndoe@gmail.com", "mdp123", "1234567890", Utilisateur.Role.LOCATAIRE, 4.5, 1985,Utilisateur.Sexe.AUTRE, LocalDate.of(2023,11,4))
    val propriété1 = Propriété(
        id = 1,
        titre = "Appartement Moderne au Centre-Ville",
        description = "Un bel appartement avec vue sur la ville et tous les équipements modernes.",
        type = "Appartement",
        adresse = "123 Rue Principale, Montréal, QC",
        nbChambres = 2,
        nbSallesDeBain = 1,
        capacitéMax = 4,
        prixParNuit = 120.0,
        photos = null,
        equipements = listOf("Wi-Fi", "Climatisation", "Cuisine équipée"),
        datesDisponibles = listOf(LocalDate.now().plusDays(1), LocalDate.now().plusDays(2)),
        animauxAcceptes = true,
        propriétaire = utilisateur1
    )

    @GetMapping
    fun obtenir_Réservation() = listOf(
        Réservation(
            id= 1,
            locataire= utilisateur1,
            propriété= propriété1,
            dateArrivée= LocalDate.of(2024,8,15),
            dateDépart= LocalDate.of(2024,8,26),
            dateRéservation= LocalDate.of(2024,6,10),
            prix= 650.00,
            status= Réservation.Status.ACCEPTE
        )

    )

    @GetMapping("/{id}")
    fun afficherRéservationParID(@PathVariable id: Int) {
        // vide
    }

    @GetMapping("/{status}")
    fun afficherRéservationParStatus(@PathVariable status : Réservation.Status) {
        // vide
    }

    @PostMapping
    fun creerUneRéservation(@PathVariable id: Int) {
        // vide
    }

    @PutMapping("/{id}")
    fun modifierUneRéservation(@PathVariable id: Int) {
        // vide
    }

    @DeleteMapping("/{id}")
    fun supprimerUneRéservation(@PathVariable id: Int) {
        // vide
    }


}
