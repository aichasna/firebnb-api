package crosemont.firebnb.Controleurs

import crosemont.firebnb.Modeles.Utilisateur

import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/utilisateurs")
class UtilisateursController {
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
            dateCréation = "2024-08-25",
            sexe = "Homme",
            anneNaissance = 2002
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
            dateCréation = "2024-02-02",
            sexe = "Femme",
            anneNaissance = 2002
            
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
            dateCréation = "2023-04-05",
            sexe = "Homme",
            anneNaissance = 1999
        )
    )
    @GetMapping("/ ")


}


