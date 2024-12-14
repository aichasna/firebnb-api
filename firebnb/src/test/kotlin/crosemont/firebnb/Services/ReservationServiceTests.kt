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

    val reservation = Réservation(
        id = 1,
        locataire = Utilisateur(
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
        ),
        propriété = Propriété(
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
            propriétaire = Utilisateur(
                id = 2, 
                nom = "Propriétaire", 
                prénom = "Test", 
                email = "proprietaire@test.com", 
                motDePasse = "password", 
                téléphone = "9876543210", 
                role = Role.PROPRIÉTAIRE,  
                scoreSatisfaction = 5.0, 
                anneeNaissance = 1980, 
                sexe = Sexe.HOMME,
                dateCréation = LocalDate.now()
            )
        ),
        dateArrive = LocalDate.now(),
        dateSortie = LocalDate.now().plusDays(3),
        dateReservation = LocalDate.now(),
        prix = 300.0,
        status = Réservation.Status.EN_ATTENTE
    )

    @Test
    fun `étant donné une réservation existante, lorsque l'on cherche la réservation par ID, on obtient la réservation`() {
        
        Mockito.`when`(mockReservationDAOImpl.chercherParId(1)).thenReturn(reservation)

        val reservationService = ReservationService(mockReservationDAOImpl) 
     
        val resultat = reservationService.obtenirReservationParId(1)

        
        assertEquals(reservation, resultat)
        Mockito.verify(mockReservationDAOImpl).chercherParId(1)
    }

   /* @Test
    fun `étant donné une réservation inexistante, lorsque l'on cherche la réservation par ID, on obtient une exception RessourceInexistanteException`() {
    val nonExistentId = 999


    Mockito.`when`(mockReservationDAOImpl.chercherParId(nonExistentId)).thenReturn(null)

    val reservationService = ReservationService(mockReservationDAOImpl)

    
    val exception = assertFailsWith<RessourceInexistanteException> {
        reservationService.obtenirReservationParId(nonExistentId)
    }

    assertEquals("Réservation introuvable pour l'ID : $nonExistentId", exception.message)
    Mockito.verify(mockReservationDAOImpl).chercherParId(nonExistentId)
    }   */

    @Test
fun `étant donné qu'une réservation est ajoutée, lorsque l'on ajoute une réservation, on obtient la réservation correctement ajoutée`() {
    Mockito.`when`(mockReservationDAOImpl.creerUneReservation(reservation)).thenReturn(reservation)
    val reservationService = ReservationService(mockReservationDAOImpl)

    val resultat = reservationService.ajouterUneReservation(reservation)

    assertEquals(reservation, resultat)
    Mockito.verify(mockReservationDAOImpl).creerUneReservation(reservation)
}

@Test
fun `étant donné une réservation existante, lorsque l'on modifie une réservation, on obtient la réservation correctement modifiée`() {
    Mockito.`when`(mockReservationDAOImpl.modifierUneReservation(1, reservation)).thenReturn(reservation)
    val reservationService = ReservationService(mockReservationDAOImpl)

    val resultat = reservationService.modifierUneReservation(1, reservation)

    assertEquals(reservation, resultat)
    Mockito.verify(mockReservationDAOImpl).modifierUneReservation(1, reservation)
}

@Test
fun `étant donné une réservation existante, lorsque l'on supprime une réservation, on obtient la réservation correctement supprimée`() {
    Mockito.doNothing().`when`(mockReservationDAOImpl).effacerUneReservation(1)
    val reservationService = ReservationService(mockReservationDAOImpl)
    reservationService.supprimerReservation(1)

    Mockito.verify(mockReservationDAOImpl).effacerUneReservation(1)
}

}
