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
import crosemont.firebnb.Propriété
import org.junit.jupiter.api.Assertions

@ExtendWith(MockitoExtension::class)
class ReservationServiceTests {

    @Mock
    lateinit var mockReservationDAOImpl: ReservationDAOImpl

    private fun créerUtilisateurTest(): Utilisateur = Utilisateur(
        id = 1,
        nom = "Test",
        prénom = "User",
        email = "test@example.com",
        motDePasse = "password",
        téléphone = "1234567890",
        role = Role.LOCATAIRE,
        scoreSatisfaction = 5.0,
        anneeNaissance = 1990,
        sexe = Sexe.HOMME,
        dateCréation = LocalDate.now()
    )

    private fun créerPropriétéTest(propriétaire: Utilisateur): Propriété = Propriété(
        id = 1,
        titre = "Propriété Test",
        description = "Description Test",
        adresse = "123 Test St.",
        nbChambres = 2,
        nbSallesDeBain = 1,
        capacitéMax = 4,
        prixParNuit = 100.0,
        animauxAcceptes = true,
        photos = emptyList(),
        equipements = emptyList(),
        datesDisponibles = emptyList(),
        propriétaire = propriétaire
    )

    private val reservation = Réservation(
        id = 1,
        locataire = créerUtilisateurTest(),
        propriété = créerPropriétéTest(créerUtilisateurTest().copy(id = 2, nom = "Propriétaire")),
        dateArrive = LocalDate.now(),
        dateSortie = LocalDate.now().plusDays(3),
        dateReservation = LocalDate.now(),
        prix = 300.0,
        status = Réservation.Status.EN_ATTENTE
    )

    @Test
    fun `étant donné une réservation avec une date d'arrivée après la date de sortie, lorsque l'on instancie la réservation, on obtient une exception`() {
        assertFailsWith<IllegalArgumentException> {
            Réservation(
                id = 1,
                locataire = créerUtilisateurTest(),
                propriété = créerPropriétéTest(créerUtilisateurTest()),
                dateArrive = LocalDate.now().plusDays(3), // Date après dateSortie
                dateSortie = LocalDate.now(),
                dateReservation = LocalDate.now(),
                prix = 300.0,
                status = Réservation.Status.EN_ATTENTE
            )
        }
    }

    @Test
    fun `étant donné une réservation avec un prix négatif, lorsque l'on instancie la réservation, on obtient une exception`() {
        assertFailsWith<IllegalArgumentException> {
            Réservation(
                id = 2,
                locataire = créerUtilisateurTest(),
                propriété = créerPropriétéTest(créerUtilisateurTest()),
                dateArrive = LocalDate.now(),
                dateSortie = LocalDate.now().plusDays(2),
                dateReservation = LocalDate.now(),
                prix = -200.0, // Prix négatif
                status = Réservation.Status.EN_ATTENTE
            )
        }
    }

    @Test
    fun `étant donné une réservation avec des dates valides, lorsque l'on instancie la réservation, on obtient une réservation correctement créée`() {
        val reservation = Réservation(
            id = 3,
            locataire = créerUtilisateurTest(),
            propriété = créerPropriétéTest(créerUtilisateurTest().copy(id = 2, nom = "Propriétaire")),
            dateArrive = LocalDate.now(),
            dateSortie = LocalDate.now().plusDays(3),
            dateReservation = LocalDate.now(),
            prix = 300.0,
            status = Réservation.Status.EN_ATTENTE
        )

        assertEquals(3, reservation.id)
        assertEquals("Test", reservation.locataire.nom)
        assertEquals("Propriété Test", reservation.propriété.titre)
        assertEquals(300.0, reservation.prix)
        assertEquals(Réservation.Status.EN_ATTENTE, reservation.status)
    }

    @Test
    fun `étant donné une réservation avec un statut, lorsque validerstatus est appelé, on obtient true si les statuts correspondent`() {
        val service = ReservationService(mockReservationDAOImpl)
        val statusValid = service.validerstatus(reservation, Réservation.Status.EN_ATTENTE)
        Assertions.assertTrue(statusValid, "Le statut doit être valide")
    }

    @Test
    fun `étant donné une base de données vide, lorsque l'on appelle obtenirReservation, on obtient une liste vide`() {
        Mockito.`when`(mockReservationDAOImpl.chercherTous()).thenReturn(emptyList())

        val service = ReservationService(mockReservationDAOImpl)
        val reservations = service.obtenirReservation()

        Assertions.assertTrue(reservations.isEmpty(), "La liste des réservations doit être vide")
    }

    @Test
    fun `étant donné une réservation inexistante, lorsque l'on appelle obtenirReservationParId, on obtient une exception`() {
        Mockito.`when`(mockReservationDAOImpl.chercherParID(99)).thenReturn(null)

        val service = ReservationService(mockReservationDAOImpl)
        assertFailsWith<RessourceInexistanteException> {
            service.obtenirReservationParId(99)
        }
    }

    @Test
    fun `étant donné une réservation valide, lorsque l'on appelle ajouterUneReservation, on obtient la réservation ajoutée`() {
        Mockito.`when`(mockReservationDAOImpl.creerUneReservation(reservation)).thenReturn(reservation)

        val service = ReservationService(mockReservationDAOImpl)
        val resultat = service.ajouterUneReservation(reservation)

        assertEquals(reservation, resultat, "La réservation retournée doit correspondre à celle ajoutée")
        Mockito.verify(mockReservationDAOImpl).creerUneReservation(reservation)
    }

    @Test
    fun `étant donné un ID de réservation valide, lorsque l'on appelle supprimerReservation, on obtient une confirmation`() {
        val service = ReservationService(mockReservationDAOImpl)

        service.supprimerReservation(1)

        Mockito.verify(mockReservationDAOImpl).effacerUneReservation(1)
    }

    @Test
    fun `étant donné un statut valide, lorsque l'on appelle obtenirReservationsParStatus, on obtient une liste de réservations`() {
        val reservations = listOf(reservation)
        Mockito.`when`(mockReservationDAOImpl.chercherParStatus("EN_ATTENTE")).thenReturn(reservations)

        val service = ReservationService(mockReservationDAOImpl)
        val resultat = service.obtenirReservationsParStatus("EN_ATTENTE")

        assertEquals(reservations, resultat, "Les réservations retournées doivent correspondre au statut fourni")
    }
}
