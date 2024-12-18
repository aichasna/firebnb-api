package crosemont.firebnb.Services

import crosemont.firebnb.DAO.ReservationDAOImpl
import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import java.time.LocalDate
import crosemont.firebnb.Modeles.Utilisateur.Role
import crosemont.firebnb.Modeles.Utilisateur.Sexe
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.junit.jupiter.api.extension.ExtendWith
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import crosemont.firebnb.Propriété
import crosemont.firebnb.Exceptions.ValidationException
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.assertThrows

@ExtendWith(MockitoExtension::class)
class ReservationModelTests {

    private val utilisateur = Utilisateur(
        id = 1,
        nom = "Doe",
        prénom = "John",
        email = "john.doe@example.com",
        motDePasse = "password",
        téléphone = "1234567890",
        role = Role.LOCATAIRE,
        anneeNaissance = 1990,
        sexe = Sexe.HOMME,
        dateCréation = LocalDate.now()
    )

    private val propriété = Propriété(
        id = 1,
        titre = "Super Appartement",
        description = "Un bel appartement en plein centre-ville.",
        adresse = "123 Rue Principale, Montréal",
        nbChambres = 2,
        nbSallesDeBain = 1,
        capacitéMax = 4,
        prixParNuit = 100.0,
        photos = listOf("photo1.jpg", "photo2.jpg"),
        equipements = listOf("Wi-Fi", "Cuisine"),
        datesDisponibles = null,
        animauxAcceptes = true,
        propriétaire = utilisateur
    )

    @Test
    fun `étant donné un utilisateur et une propriété valides, quand je crée une réservation avec des données valides, alors la réservation est créée avec succès`() {
        val réservation = Réservation(
            id = 1,
            locataire = utilisateur,
            propriété = propriété,
            dateArrive = LocalDate.of(2024, 12, 20),
            dateSortie = LocalDate.of(2024, 12, 25),
            dateReservation = LocalDate.now(),
            prix = 500.0,
            status = Réservation.Status.EN_ATTENTE
        )
        assertNotNull(réservation)
    }

    @Test
    fun `étant donné un utilisateur et une propriété valides, quand je crée une réservation avec une date d'arrivée après la date de sortie, alors une ValidationException est levée`() {
        val exception = assertThrows<ValidationException> {
            Réservation(
                id = 1,
                locataire = utilisateur,
                propriété = propriété,
                dateArrive = LocalDate.of(2024, 12, 25),
                dateSortie = LocalDate.of(2024, 12, 20),
                dateReservation = LocalDate.now(),
                prix = 500.0,
                status = Réservation.Status.EN_ATTENTE
            )
        }
        assertEquals("La date d'arrivée doit être avant la date de sortie.", exception.message)
    }

    @Test
    fun `étant donné un utilisateur et une propriété valides, quand je crée une réservation avec un prix négatif, alors une ValidationException est levée`() {
        val exception = assertThrows<ValidationException> {
            Réservation(
                id = 1,
                locataire = utilisateur,
                propriété = propriété,
                dateArrive = LocalDate.of(2024, 12, 20),
                dateSortie = LocalDate.of(2024, 12, 25),
                dateReservation = LocalDate.now(),
                prix = -100.0,
                status = Réservation.Status.EN_ATTENTE
            )
        }
        assertEquals("Le prix ne peut pas être négatif.", exception.message)
    }
}