import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue
import crosemont.firebnb.Modeles.Utilisateur

class UtilisateurConstructeurTests {
    
      @Test
         fun `Étant donné un utilisateur avec un prénom et un nom valides, lorsque l'utilisateur est instancié, alors on obtient l'utilisateur avec les bonnes valeurs`() {
            val utilisateur = Utilisateur(
                id = 1,
                nom = "Dupont",
                prénom = "Alice",
                email = "alice.dupont@example.com",
                motDePasse = "password123",
                téléphone = "514-123-4567",
                role = Utilisateur.Role.LOCATAIRE,
                scoreSatisfaction = 4.5,
                anneeNaissance = 1990,
                sexe = Utilisateur.Sexe.FEMME,
                dateCréation = java.time.LocalDate.of(2020, 5, 15)
            )
    
            assertEquals("Dupont", utilisateur.nom)
            assertEquals("Alice", utilisateur.prénom)
            assertEquals("alice.dupont@example.com", utilisateur.email)
            assertEquals("password123", utilisateur.motDePasse)
            assertEquals("514-123-4567", utilisateur.téléphone)
            assertEquals(Utilisateur.Role.LOCATAIRE, utilisateur.role)
            assertEquals(4.5, utilisateur.scoreSatisfaction)
            assertEquals(1990, utilisateur.anneeNaissance)
            assertEquals(Utilisateur.Sexe.FEMME, utilisateur.sexe)
            assertEquals(java.time.LocalDate.of(2020, 5, 15), utilisateur.dateCréation)
        }
    
        @Test
        fun `Étant donné un utilisateur avec un email vide, lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 2,
                    nom = "Martin",
                    prénom = "Bob",
                    email = "",
                    motDePasse = "password456",
                    téléphone = "514-987-6543",
                    role = Utilisateur.Role.PROPRIÉTAIRE,
                    scoreSatisfaction = 3.8,
                    anneeNaissance = 1985,
                    sexe = Utilisateur.Sexe.HOMME,
                    dateCréation = java.time.LocalDate.of(2021, 3, 10)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec un prénom trop court (moins de 3 caractères), lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 3,
                    nom = "Leclerc",
                    prénom = "Al", 
                    email = "bob.smith@example.com",
                    motDePasse = "password456",
                    téléphone = "514-987-6543",
                    role = Utilisateur.Role.PROPRIÉTAIRE,
                    scoreSatisfaction = 3.8,
                    anneeNaissance = 1985,
                    sexe = Utilisateur.Sexe.HOMME,
                    dateCréation = java.time.LocalDate.of(2021, 3, 10)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec une date de création invalide (dans le futur), lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 4,
                    nom = "Bernard",
                    prénom = "Claude",
                    email = "claude.bernard@example.com",
                    motDePasse = "password789",
                    téléphone = "514-555-1234",
                    role = Utilisateur.Role.LOCATAIRE,
                    scoreSatisfaction = 4.0,
                    anneeNaissance = 1988,
                    sexe = Utilisateur.Sexe.HOMME,
                    dateCréation = java.time.LocalDate.of(2025, 12, 31)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec une note de satisfaction négative, lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 5,
                    nom = "Petit",
                    prénom = "Sophie",
                    email = "sophie.petit@example.com",
                    motDePasse = "password101",
                    téléphone = "514-666-7777",
                    role = Utilisateur.Role.LOCATAIRE,
                    scoreSatisfaction = -1.0,
                    anneeNaissance = 1992,
                    sexe = Utilisateur.Sexe.FEMME,
                    dateCréation = java.time.LocalDate.of(2022, 4, 10)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec un sexe invalide, lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 6,
                    nom = "Durand",
                    prénom = "Julien",
                    email = "julien.durand@example.com",
                    motDePasse = "password202",
                    téléphone = "514-777-8888",
                    role = Utilisateur.Role.PROPRIÉTAIRE,
                    scoreSatisfaction = 4.5,
                    anneeNaissance = 1980,
                    sexe = Utilisateur.Sexe.valueOf("INCONNU"),
                    dateCréation = java.time.LocalDate.of(2020, 1, 1)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec une date de naissance future, lorsque l'utilisateur est instancié, alors une exception est levée`() {
            assertFailsWith<IllegalArgumentException> {
                Utilisateur(
                    id = 7,
                    nom = "Legrand",
                    prénom = "Emilie",
                    email = "emilie.legrand@example.com",
                    motDePasse = "password303",
                    téléphone = "514-888-9999",
                    role = Utilisateur.Role.LOCATAIRE,
                    scoreSatisfaction = 4.7,
                    anneeNaissance = 2025,
                    sexe = Utilisateur.Sexe.FEMME,
                    dateCréation = java.time.LocalDate.of(2021, 5, 10)
                )
            }
        }
    
        @Test
        fun `Étant donné un utilisateur avec un rôle valide, lorsque l'utilisateur est instancié, alors il obtient le bon rôle`() {
            val utilisateur = Utilisateur(
                id = 8,
                nom = "Dufresne",
                prénom = "Sophie",
                email = "sophie.dufresne@example.com",
                motDePasse = "password404",
                téléphone = "514-999-1111",
                role = Utilisateur.Role.LOCATAIRE,
                scoreSatisfaction = 4.0,
                anneeNaissance = 1993,
                sexe = Utilisateur.Sexe.FEMME,
                dateCréation = java.time.LocalDate.of(2021, 6, 10)
            )
    
            assertEquals(Utilisateur.Role.LOCATAIRE, utilisateur.role)
        }
    }
