package crosemont.firebnb.Services

import crosemont.firebnb.DAO.PropriétéDAO
import crosemont.firebnb.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Exceptions.ValidationException
import crosemont.firebnb.Propriété
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.DateDisponible
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mock
import org.mockito.InjectMocks
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.junit.jupiter.MockitoExtension
import org.junit.jupiter.api.extension.ExtendWith
import java.time.LocalDate
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith


@ExtendWith(MockitoExtension::class)
class PropriétéServiceTests {

    @Mock
    lateinit var mockPropriétéDAO: PropriétéDAO

    @InjectMocks
    lateinit var service: PropriétéService

    val propriétéTest = Propriété(
        id = 1,
        titre = "Appartement",
        description = "Spacious apartment",
        adresse = "123 Rue Exemple",
        nbChambres = 2,
        nbSallesDeBain = 1,
        capacitéMax = 4,
        prixParNuit = 100.0,
        photos = listOf("photo1.jpg", "photo2.jpg"),
        equipements = listOf("WiFi", "Télévision"),
        datesDisponibles = listOf(
            DateDisponible(
                dateDebut = LocalDate.now(),
                dateFin = LocalDate.now().plusDays(1)
            )
        ),
        animauxAcceptes = true,
        propriétaire = Utilisateur(
            id = 1,
            nom = "John",
            prénom = "Doe",
            email = "johndoe@example.com",
            motDePasse = "securepassword",
            téléphone = "1234567890",
            role = Utilisateur.Role.PROPRIÉTAIRE,
            scoreSatisfaction = 4.5,
            anneeNaissance = 1985,
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = LocalDate.of(2022, 1, 1)
        )
    )


    @Test
    fun `Étant donné qu'une propriété existe, lorsque je cherche la propriété par ID, alors j'obtiens la propriété correspondante`() {
        // Étant donné que
        Mockito.doReturn(propriétéTest).`when`(mockPropriétéDAO).chercherParId(1)

        // Lorsque
        val résultatObtenu = service.chercherPropriétéParId(1)

        // Alors
        assertEquals(propriétéTest, résultatObtenu)
    }

    @Test
    fun `Étant donné qu'une propriété n'existe pas, lorsque je cherche par ID, alors j'obtiens une exception RessourceInexistanteException`() {
        // Étant donné que
        Mockito.doReturn(null).`when`(mockPropriétéDAO).chercherParId(2)

        // Lorsque
        val exception = assertThrows<RessourceInexistanteException> {
            service.chercherPropriétéParId(2)
        }

        // Alors
        assertEquals("La propriété avec l'ID 2 n'existe pas.", exception.message)
    }
    }

    @Test
    fun `Étant donné qu'un type de propriété est fourni, lorsque je cherche par type, alors j'obtiens une liste de propriétés`() {
        // Étant donné que
        val listePropriétés = listOf(propriétéTest)
        Mockito.doReturn(listePropriétés).`when`(mockPropriétéDAO).chercherParType("Appartement")

        // Lorsque
        val résultatObtenu = service.chercherPropriétésParType("Appartement")

        // Alors
        assertEquals(listePropriétés, résultatObtenu)
    }

    @Test
    fun `Étant donné qu'aucune propriété n'existe pour le type donné, lorsque je cherche par type, alors j'obtiens une exception RessourceInexistanteException`() {
        // Étant donné que
        Mockito.doReturn(emptyList<Propriété>()).`when`(mockPropriétéDAO).chercherParType("Bungalow")

        // Lorsque
        assertFailsWith<RessourceInexistanteException> {
            service.chercherPropriétésParType("Bungalow")
        }
    }

    @Test
    fun `Étant donné une adresse, lorsque je cherche par adresse, alors j'obtiens une liste de propriétés`() {
        // Étant donné que
        val listePropriétés = listOf(propriétéTest)
        Mockito.doReturn(listePropriétés).`when`(mockPropriétéDAO).chercherParAdresse("123 Rue Exemple")

        // Lorsque
        val résultatObtenu = service.chercherPropriétésParAdresse("123 Rue Exemple")

        // Alors
        assertEquals(listePropriétés, résultatObtenu)
    }

    @Test
    fun `Étant donné qu'aucune propriété n'existe pour l'adresse donnée, lorsque je cherche par adresse, alors j'obtiens une exception RessourceInexistanteException`() {
        // Étant donné que
        Mockito.doReturn(emptyList<Propriété>()).`when`(mockPropriétéDAO).chercherParAdresse("456 Rue Inexistante")

        // Lorsque
        assertFailsWith<RessourceInexistanteException> {
            service.chercherPropriétésParAdresse("456 Rue Inexistante")
        }
    }

    @Test
    fun `Étant donné un prix valide, lorsque je cherche une propriété par prix, alors j'obtiens la liste des propriétés correspondantes`() {
        // Étant donné que
        val listePropriétés = listOf(propriétéTest)
        Mockito.doReturn(listePropriétés).`when`(mockPropriétéDAO).chercherParPrix(100.0)

        // Lorsque
        val résultatObtenu = service.chercherPropriétéParPrix(100.0)

        // Alors
        assertEquals(listePropriétés, résultatObtenu)
    }

    @Test
    fun `Étant donné un prix invalide inférieur ou égal à zéro, lorsque je cherche une propriété par prix, alors j'obtiens une exception ValidationException`() {
        // Lorsque
        assertFailsWith<ValidationException> {
            service.chercherPropriétéParPrix(0.0)
        }
    }

    @Test
    fun `Étant donné une propriété valide, lorsque j'ajoute une propriété, alors j'obtiens la propriété ajoutée`() {
        // Étant donné que
        Mockito.doReturn(propriétéTest).`when`(mockPropriétéDAO).ajouter(any())

        // Lorsque
        val résultatObtenu = service.ajouterPropriété(propriétéTest)

        // Alors
        assertEquals(propriétéTest, résultatObtenu)
    }

    @Test
    fun `Étant donné une propriété valide, lorsque je modifie une propriété, alors j'obtiens la propriété modifiée`() {
        // Étant donné que
        Mockito.doReturn(propriétéTest).`when`(mockPropriétéDAO).modifier(eq(1), any())

        // Lorsque
        val résultatObtenu = service.modifierPropriété(1, propriétéTest)

        // Alors
        assertEquals(propriétéTest, résultatObtenu)
    }

    @Test
    fun `Étant donné une propriété inexistante, lorsque j'essaie de la modifier, alors j'obtiens une exception RessourceInexistanteException`() {
        // Étant donné que
        Mockito.doReturn(null).`when`(mockPropriétéDAO).modifier(eq(1), any())

        // Lorsque
        assertFailsWith<RessourceInexistanteException> {
            service.modifierPropriété(1, propriétéTest)
        }
    }

    @Test
    fun `Étant donné une propriété valide, lorsque je supprime la propriété, alors elle est supprimée`() {
        // Étant donné que
        Mockito.doReturn(propriétéTest).`when`(mockPropriétéDAO).chercherParId(1)

        // Lorsque
        service.effacerPropriété(1)

        // Alors
        Mockito.verify(mockPropriétéDAO).effacer(1)
    }

    @Test
    fun `Étant donné une propriété inexistante, lorsque j'essaie de la supprimer, alors j'obtiens une exception RessourceInexistanteException`() {
        // Étant donné que
        Mockito.doReturn(null).`when`(mockPropriétéDAO).chercherParId(1)

        // Lorsque
        assertFailsWith<RessourceInexistanteException> {
            service.effacerPropriété(1)
        }
    }

}