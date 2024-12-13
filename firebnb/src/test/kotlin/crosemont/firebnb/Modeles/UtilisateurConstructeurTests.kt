package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Utilisateur
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.fail
import java.time.LocalDate

class UtilisateurConstructeurTests {

	@Test
	fun `Étant donné une liste Selim, lorsqu'on instancie un Joueur avec ce prénom valide, on obtient le prénom`(){
		val joueur = Joueur(1, "Selim")
		val résultat_obtenu = joueur.prenom
		
		assertEquals( "Selim", résultat_obtenu )
	}
	@Test
    fun `Étant donné un utilisateur avec un prénom valide, lorsqu'on instancie un Utilisateur, on obtient le prénom correct`() {

        val utilisateur = Utilisateur(
            id = 1,
            nom = "Dupont",
            prénom = "Jean",
            email = "jean.dupont@example.com",
            motDePasse = "1234",
            téléphone = "5141234567",
            role = Utilisateur.Role.PROPRIÉTAIRE,
            scoreSatisfaction = 4.5,
            anneeNaissance = 1980,
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.now()
        )
        
   
        val résultat_obtenu = utilisateur.prénom
        
      
        assertEquals("Jean", résultat_obtenu)
    }

    @Test
    fun `Étant donné un utilisateur avec une date de naissance valide, lorsqu'on instancie un Utilisateur, on obtient la date de naissance correcte`() {

        val utilisateur = Utilisateur(
            id = 2,
            nom = "Smith",
            prénom = "Alice",
            email = "alice.smith@example.com",
            motDePasse = "abcd",
            téléphone = "5149876543",
            role = Utilisateur.Role.LOCATAIRE,
            scoreSatisfaction = 4.2,
            anneeNaissance = 1992,
            sexe = Utilisateur.Sexe.FEMME,
            dateCréation = LocalDate.now()
        )
        

        val résultat_obtenu = utilisateur.anneeNaissance
        

        assertEquals(1992, résultat_obtenu)
    }

    @Test
    fun `Étant donné un utilisateur avec un rôle valide, lorsqu'on instancie un Utilisateur, on obtient le rôle correct`() {
       
        val utilisateur = Utilisateur(
            id = 3,
            nom = "Brown",
            prénom = "Charlie",
            email = "charlie.brown@example.com",
            motDePasse = "password",
            téléphone = "5144567890",
            role = Utilisateur.Role.LOCATAIRE,
            scoreSatisfaction = 3.8,
            anneeNaissance = 1990,
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.now()
        )
        
      
        val résultat_obtenu = utilisateur.role
        
     
        assertEquals(Utilisateur.Role.LOCATAIRE, résultat_obtenu)
    }

    @Test
    fun `Étant donné un utilisateur avec un email invalide, lorsqu'on instancie un Utilisateur,  on obtient une exception  leve`() {
    
        val exception = assertFailsWith<IllegalArgumentException> {
            Utilisateur(
                id = 4,
                nom = "Test",
                prénom = "InvalidEmail",
                email = "invalidEmail.com", 
                motDePasse = "password",
                téléphone = "5146543210",
                role = Utilisateur.Role.PROPRIÉTAIRE,
                scoreSatisfaction = 4.0,
                anneeNaissance = 1985,
                sexe = Utilisateur.Sexe.AUTRE,
                dateCréation = LocalDate.now()
            )
        }
        
     
        assertEquals("Email invalide", exception.message)
    }

    @Test
    fun `Étant donné un utilisateur sans date de naissance, lorsqu'on instancie un Utilisateur,  on obtient la date de naissance peut être null`() {
        
        val utilisateur = Utilisateur(
            id = 5,
            nom = "Green",
            prénom = "John",
            email = "john.green@example.com",
            motDePasse = "securepassword",
            téléphone = "5141237890",
            role = Utilisateur.Role.LOCATAIRE,
            scoreSatisfaction = 4.5,
            anneeNaissance = null,  // Pas de date de naissance
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.now()
        )
        
      
        val résultat_obtenu = utilisateur.anneeNaissance
        
       
        assertEquals(null, résultat_obtenu)
    }


}
