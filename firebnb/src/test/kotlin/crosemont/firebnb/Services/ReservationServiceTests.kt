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
import org.junit.jupiter.api.assertThrows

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

    private fun créerReservationTest(utilisateur: Utilisateur): Réservation = Réservation(
        id = 1,
        locataire = utilisateur,
        propriété = créerPropriétéTest(utilisateur),
        dateArrive = LocalDate.now(),
        dateSortie = LocalDate.now().plusDays(3),
        dateReservation = LocalDate.now(),
        prix = 300.0,
        status = Réservation.Status.EN_ATTENTE
    )


    @Test
    fun `étant donné une réservation valide, quand on ajoute la réservation, elle est correctement ajoutée`() {
        val utilisateur = créerUtilisateurTest()
        val reservation = créerReservationTest(utilisateur)
        val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
        Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to utilisateur.email))

        Mockito.`when`(mockReservationDAOImpl.creerUneReservation(reservation)).thenReturn(reservation)

        val service = ReservationService(mockReservationDAOImpl)
        val résultat = service.ajouterUneReservation(reservation, jwt)

        assertEquals(reservation, résultat, "La réservation doit être ajoutée correctement.")
        Mockito.verify(mockReservationDAOImpl).creerUneReservation(reservation)
    }
    

    @Test
fun `étant donné un ID inexistant, quand on demande la réservation, une RessourceInexistanteException est levée`() {
    val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
    Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to "test@example.com"))

    Mockito.`when`(mockReservationDAOImpl.chercherParID(99)).thenReturn(null)

    val service = ReservationService(mockReservationDAOImpl)

    assertThrows<RessourceInexistanteException> {
        service.obtenirReservationParId(99, jwt)
    }
}


@Test
fun `étant donné une liste de réservations, quand on appelle obtenirReservations, les réservations associées au locataire sont retournées`() {
    val utilisateur = créerUtilisateurTest()
    val reservation = créerReservationTest(utilisateur)
    val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
    Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to utilisateur.email))
    Mockito.`when`(mockReservationDAOImpl.chercherTous()).thenReturn(listOf(reservation))

    val service = ReservationService(mockReservationDAOImpl)
    val résultats = service.obtenirReservations(jwt)

    assertEquals(1, résultats.size, "Une seule réservation doit être retournée.")
    assertEquals(reservation, résultats[0], "La réservation retournée doit correspondre.")
}

    @Test
    fun `étant donné un email non associé, quand on appelle obtenirReservations, une RessourceInexistanteException est levée`() {
        val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
        Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to "nonexistent@example.com"))

        Mockito.`when`(mockReservationDAOImpl.chercherTous()).thenReturn(emptyList())

        val service = ReservationService(mockReservationDAOImpl)

        assertThrows<RessourceInexistanteException> {
            service.obtenirReservations(jwt)
        }
    }

    @Test
    fun `étant donné une réservation valide, quand on modifie la réservation, elle est correctement modifiée`() {
        val utilisateur = créerUtilisateurTest()
        val reservation = créerReservationTest(utilisateur)
        val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
        Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to utilisateur.email))
        Mockito.`when`(mockReservationDAOImpl.chercherParID(1)).thenReturn(reservation)
        Mockito.`when`(mockReservationDAOImpl.modifierUneReservation(1, reservation)).thenReturn(reservation)

        val service = ReservationService(mockReservationDAOImpl)
        val résultat = service.modifierUneReservation(1, reservation, jwt)

        assertEquals(reservation, résultat, "La réservation doit être modifiée correctement.")
        Mockito.verify(mockReservationDAOImpl).modifierUneReservation(1, reservation)
    }

    @Test
    fun `étant donné une réservation existante, quand on supprime la réservation, elle est correctement supprimée`() {
        val utilisateur = créerUtilisateurTest()
        val reservation = créerReservationTest(utilisateur)
        val jwt = Mockito.mock(org.springframework.security.oauth2.jwt.Jwt::class.java)
        Mockito.`when`(jwt.claims).thenReturn(mapOf("http://idefix.dti.crosemont.quebec:9028/email" to utilisateur.email))
        Mockito.`when`(mockReservationDAOImpl.chercherParID(1)).thenReturn(reservation)

        val service = ReservationService(mockReservationDAOImpl)
        service.supprimerReservation(1, jwt)

        Mockito.verify(mockReservationDAOImpl).effacerUneReservation(1)
    }

    @Test
    fun `étant donné une réservation avec un statut, quand on valide le statut, le résultat est correct`() {
        val utilisateur = créerUtilisateurTest()
        val reservation = créerReservationTest(utilisateur)

        val service = ReservationService(mockReservationDAOImpl)
        val résultat = service.validerstatus(reservation, Réservation.Status.EN_ATTENTE)

        assertEquals(true, résultat, "Le statut doit être valide.")
    }
    
    
}
