package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import crosemont.firebnb.DAO.ReservationDAOImpl
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.boot.test.context.SpringBootTest
import java.time.LocalDate
import kotlin.test.assertEquals
import kotlin.test.assertNull

@SpringBootTest
class RéservationTests {
    private lateinit var jdbcTemplateMock: JdbcTemplate
    private lateinit var reservationDAO: ReservationDAOImpl

    @BeforeEach
    fun setup() {
        jdbcTemplateMock = mock(JdbcTemplate::class.java)
        reservationDAO = ReservationDAOImpl(jdbcTemplateMock)
    }

    @Test
    fun `Étant donné que la base de données contient des réservations, Lorsque chercherTous est appelé, On obtient une liste de réservations`() {
        // Préparation des données
        val reservation = Réservation(
            id = 1,
            utilisateurId = Utilisateur(1, "John", "Doe", "john.doe@example.com", "password", "123456", Utilisateur.Role.LOCATAIRE, 4.5, 1990, Utilisateur.Sexe.MASCULIN, LocalDate.now()),
            proprieteId = Propriété(1, "Appartement Paris", "Un bel appartement", "Paris", 3, 1, 4, 100.0, emptyList(), emptyList(), emptyList(), Utilisateur(2, "Alice", "Dupont", "alice.dupont@example.com", "password", "654321", Utilisateur.Role.PROPRIETAIRE, 4.8, 1985, Utilisateur.Sexe.FEMININ, LocalDate.now())),
            dateArrive = LocalDate.now(),
            dateSortie = LocalDate.now().plusDays(3),
            dateReservation = LocalDate.now(),
            prix = 300.0,
            status = Réservation.Status.EN_ATTENTE
        )

        `when`(jdbcTemplateMock.query(anyString(), any<RowMapper<Réservation>>(), any())).thenReturn(listOf(reservation))

     
        val reservations = reservationDAO.chercherTous()

    
        assertEquals(1, reservations.size)
        assertEquals(1, reservations[0].id)
        assertEquals("Appartement Paris", reservations[0].proprieteId.titre)
    }

    @Test
    fun `Étant donné qu'il n'y a pas de réservation pour l'ID donné, Lorsque chercherParID est appelé, On obtient null`() {
        
        `when`(jdbcTemplateMock.query(anyString(), any<RowMapper<Réservation>>(), eq(99))).thenReturn(emptyList())

        val reservation = reservationDAO.chercherParID(99)

  
        assertNull(reservation)
    }

    @Test
    fun `Étant donné que les données sont valides, Lorsque creerUneReservation est appelé, On obtient une réservation avec un ID généré`() {
       
        val reservation = Réservation(
            id = 0, 
            utilisateurId = Utilisateur(1, "John", "Doe", "john.doe@example.com", "password", "123456", Utilisateur.Role.LOCATAIRE, 4.5, 1990, Utilisateur.Sexe.MASCULIN, LocalDate.now()),
            proprieteId = Propriété(1, "Appartement Paris", "Un bel appartement", "Paris", 3, 1, 4, 100.0, emptyList(), emptyList(), emptyList(), Utilisateur(2, "Alice", "Dupont", "alice.dupont@example.com", "password", "654321", Utilisateur.Role.PROPRIETAIRE, 4.8, 1985, Utilisateur.Sexe.FEMININ, LocalDate.now())),
            dateArrive = LocalDate.now(),
            dateSortie = LocalDate.now().plusDays(3),
            dateReservation = LocalDate.now(),
            prix = 300.0,
            status = Réservation.Status.EN_ATTENTE
        )

        // Simulation de l'insertion de la réservation
        `when`(jdbcTemplateMock.update(anyString(), any(), any(), any(), any(), any(), any())).thenReturn(1)
        `when`(jdbcTemplateMock.queryForObject("SELECT LAST_INSERT_ID()", Int::class.java)).thenReturn(1)

        // Exécution du test
        val createdReservation = reservationDAO.creerUneReservation(reservation)

        // Assertions
        assertEquals(1, createdReservation.id)
        assertEquals("Appartement Paris", createdReservation. proprieteId.titre)
    }

    @Test
    fun `Étant donné que la réservation existe, Lorsque modifierUneReservation est appelé, On obtient la réservation modifiée avec les mêmes ID`() {
 
        val reservation = Réservation(
            id = 1,
            utilisateurId = Utilisateur(1, "John", "Doe", "john.doe@example.com", "password", "123456", Utilisateur.Role.LOCATAIRE, 4.5, 1990, Utilisateur.Sexe.MASCULIN, LocalDate.now()),
            proprieteId = Propriété(1, "Appartement Paris", "Un bel appartement", "Paris", 3, 1, 4, 100.0, emptyList(), emptyList(), emptyList(), Utilisateur(2, "Alice", "Dupont", "alice.dupont@example.com", "password", "654321", Utilisateur.Role.PROPRIETAIRE, 4.8, 1985, Utilisateur.Sexe.FEMININ, LocalDate.now())),
            dateArrive = LocalDate.now(),
            dateSortie = LocalDate.now().plusDays(3),
            dateReservation = LocalDate.now(),
            prix = 300.0,
            status = Réservation.Status.EN_ATTENTE
        )


        `when`(jdbcTemplateMock.update(anyString(), any(), any(), any(), any(), any(), any(), any())).thenReturn(1)

    
        val updatedReservation = reservationDAO.modifierUneReservation(1, reservation)

   
        assertEquals(1, updatedReservation.id)
        assertEquals("Appartement Paris", updatedReservation.proprieteId.titre)
    }
}