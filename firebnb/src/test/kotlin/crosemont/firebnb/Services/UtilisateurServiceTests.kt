package crosemont.firebnb.Services

import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.Test

import crosemont.firebnb.DAO.JoueursDAO
import crosemont.firebnb.Modeles.*
import crosemont.firebnb.Controleurs.Exceptions
import crosemont.firebnb.Exceptions.RessourceInexistanteException

@ExtendWith(MockitoExtension::class)
class UtilisateursServiceTests {

    @Mock
    lateinit var mockDAO: JoueursDAO

    val alice = Joueur(id = 1,
                       prenom = "Alice",
                       cours = listOf(Cours("420-G66", "Service d'échange de données")),
                       sports = listOf("basketball", "soccer"),
                       instruments = listOf("flute"),
                       aliments = listOf("pizza"),
                       series = listOf("Game of Thrones", "X Files"))

    val bob = Joueur(id = 12,
                     prenom = "Bob",
                     cours = listOf(Cours("420-G66", "Service d'échange de données"),
                                    Cours("420-G55", "Applications natives 3"),
                                    Cours("420-G63", "Applications web 3")),
                     sports = listOf("course à pied", "tennis"),
                     instruments = listOf(),
                     aliments = listOf("spaghetti", "pâté chinois", "club sandwich"),
                     series = listOf("Dr. House", "Lie to me"))

    val charlie = Joueur(id = 32,
                         prenom = "Charlie",
                         cours = listOf(Cours("420-G66", "Service d'échange de données"),
                                        Cours("420-G55", "Applications natives 3")),
                         sports = listOf(),
                         instruments = listOf("saxophone"),
                         aliments = listOf("poulet piri", "baccala"),
                         series = listOf("les enquêtes de Murdoch"))

    @Test
    fun `étant donné un joueur d'ID 1, lorsqu'on cherche le joueur par ID, on obtient le Joueur complet`() {
        // Étant donné que nous avons un joueur avec ID 1
        Mockito.doReturn(alice).`when`(mockDAO).chercherParId(1)

        val cobaye = JoueursService(mockDAO)

        // Lorsque on cherche ce joueur par son ID
        val résultat_obtenu = cobaye.obtenirJoueurParId(1)

        // On obtient le joueur attendu
        val résultat_attendu = alice
        assertEquals(résultat_attendu, résultat_obtenu)
    }

    @Test
    fun `étant donné une banque de joueurs, lorsqu'on cherche un joueur avec un identifiant non existant, on obtient une RessourceInexistanteException`() {
        // Étant donné qu'il n'y a pas de joueur avec l'ID 2
        Mockito.doReturn(null).`when`(mockDAO).chercherParId(2)

        val cobaye = JoueursService(mockDAO)

        // Lorsque on cherche un joueur avec un identifiant non existant
        // On obtient une RessourceInexistanteException
        assertFailsWith<RessourceInexistanteException> {
            cobaye.obtenirJoueurParId(2)
        }
    }

    @Test
    fun `étant donné que l'utilisateur a le rôle ADMIN, lorsque je valide son droit ADMIN, on obtient true`() {
        // Étape 1: Création d'un utilisateur avec rôle ADMIN
        val utilisateur = Utilisateur(id = 1, email = "user@domain.com", role = Utilisateur.Role.ADMIN)

        // Étape 2: Vérification du rôle
        val result = service.validerDroit(utilisateur, Utilisateur.Role.ADMIN)

        // Étape 3: Assertion
        assertTrue(result)
    }

    @Test
    fun `étant donné que l'utilisateur a le rôle USER, lorsque je valide son droit ADMIN, on obtient false`() {
        // Étape 1: Création d'un utilisateur avec rôle USER
        val utilisateur = Utilisateur(id = 1, email = "user@domain.com", role = Utilisateur.Role.USER)

        // Étape 2: Vérification du rôle
        val result = service.validerDroit(utilisateur, Utilisateur.Role.ADMIN)

        // Étape 3: Assertion
        assertFalse(result)
    }
}
