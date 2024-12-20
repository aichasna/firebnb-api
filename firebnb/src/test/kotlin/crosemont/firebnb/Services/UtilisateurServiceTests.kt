package crosemont.firebnb.Services

import crosemont.firebnb.Modeles.*
import crosemont.firebnb.Propriété
import crosemont.firebnb.DAO.UtilisateursDAO
import crosemont.firebnb.Exceptions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

@ExtendWith(MockitoExtension::class)
class UtilisateurServiceTests {

    val mockDAO = Mockito.mock(UtilisateursDAO::class.java)

    val alice = Utilisateur(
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

    val bob = Utilisateur(
        id = 2,
        nom = "Smith",
        prénom = "Bob",
        email = "bob.smith@example.com",
        motDePasse = "password456",
        téléphone = "514-987-6543",
        role = Utilisateur.Role.PROPRIÉTAIRE,
        scoreSatisfaction = 3.8,
        anneeNaissance = 1985,
        sexe = Utilisateur.Sexe.HOMME,
        dateCréation = java.time.LocalDate.of(2021, 3, 10)
    )

    val reservation1 = Réservation(id = 1, locataire = alice, propriété = Propriété(id = 1, titre = "Propriété 1", description = "Une propriété", adresse = "123 Rue A", nbChambres = 3, nbSallesDeBain = 2, capacitéMax = 4, prixParNuit = 100.0, photos = listOf("photo1.jpg"), equipements = listOf("WiFi", "Clim"), datesDisponibles = emptyList(), animauxAcceptes = true, propriétaire = bob), dateArrive = java.time.LocalDate.of(2024, 5, 10), dateSortie = java.time.LocalDate.of(2024, 5, 15), dateReservation = java.time.LocalDate.now(), prix = 500.0, status = Réservation.Status.EN_ATTENTE)

    @Test
    fun `étant donné un utilisateur avec ID 1 lorsqu'on cherche l'utilisateur par ID, on obtient l'utilisateur complet`() {
        Mockito.doReturn(alice).`when`(mockDAO).chercherParId(1)

        val service = UtilisateurService(mockDAO)

        val résultat_obtenu = service.chercherParId(1)

        val résultat_attendu = alice

        assertEquals(résultat_attendu, résultat_obtenu)
    }

    @Test
    fun `étant donné une base d'utilisateurs, lorsqu'on cherche un utilisateur avec un ID non existant, on obtient une RessourceInexistanteException`() {
        Mockito.doReturn(null).`when`(mockDAO).chercherParId(2)

        val service = UtilisateurService(mockDAO)

        assertFailsWith<RessourceInexistanteException> {
            service.chercherParId(2)
        }
    }

    @Test
    fun `étant donné un utilisateur existant, lorsqu'on tente d'ajouter un utilisateur avec un email déjà existant, on obtient une ConflitAvecUneRessourceExistanteException`() {
        Mockito.doReturn(bob).`when`(mockDAO).chercherParEmail("bob.smith@example.com")

        val service = UtilisateurService(mockDAO)

        val utilisateurConflit = Utilisateur(
            id = 3,
            nom = "Brown",
            prénom = "Charlie",
            email = "bob.smith@example.com",  // Email existant
            motDePasse = "password789",
            téléphone = "514-555-1234",
            role = Utilisateur.Role.LOCATAIRE,
            scoreSatisfaction = 4.0,
            anneeNaissance = 1992,
            sexe = Utilisateur.Sexe.HOMME,
            dateCréation = java.time.LocalDate.of(2022, 4, 10)
        )

        assertFailsWith<ConflitAvecUneRessourceExistanteException> {
            service.ajouter(utilisateurConflit)
        }
    }

    @Test
    fun `étant donné un utilisateur, lorsqu'on cherche toutes les réservations d'un utilisateur, on obtient la liste des réservations`() {
        Mockito.doReturn(listOf(reservation1)).`when`(mockDAO).chercherReservationsParUtilisateur(1)

        val service = UtilisateurService(mockDAO)

        val résultat_obtenu = service.chercherReservationsParUtilisateur(1)

        val résultat_attendu = listOf(reservation1)

        assertEquals(résultat_attendu, résultat_obtenu)
    }

    @Test
    fun `étant donné un utilisateur inexistant, lorsqu'on cherche ses réservations, on obtient une RessourceInexistanteException`() {
        Mockito.doReturn(null).`when`(mockDAO).chercherParId(999)

        val service = UtilisateurService(mockDAO)

        assertFailsWith<RessourceInexistanteException> {
            service.chercherReservationsParUtilisateur(999)
        }
    }

    @Test
    fun `étant donné un utilisateur et une réservation, lorsqu'on cherche une réservation précise, on obtient la réservation correspondante`() {
        Mockito.doReturn(reservation1).`when`(mockDAO).chercherUneReservationParUtilisateur(1, 1)

        val service = UtilisateurService(mockDAO)

        val résultat_obtenu = service.chercherUneReservationParUtilisateur(1, 1)

        val résultat_attendu = reservation1

        assertEquals(résultat_attendu, résultat_obtenu)
    }

    @Test
    fun `étant donné un utilisateur, lorsqu'on cherche une réservation qui n'existe pas, on obtient une RessourceInexistanteException`() {
        Mockito.doReturn(null).`when`(mockDAO).chercherUneReservationParUtilisateur(1, 999)

        val service = UtilisateurService(mockDAO)

        assertFailsWith<RessourceInexistanteException> {
            service.chercherUneReservationParUtilisateur(1, 999)
        }
    }

    @Test
    fun `étant donné un utilisateur existant, lorsqu'on modifie ses informations, on obtient l'utilisateur modifié`() {
        val utilisateurModifie = alice.copy(motDePasse = "newpassword123")

        Mockito.doReturn(alice).`when`(mockDAO).chercherParId(1)
        Mockito.doReturn(utilisateurModifie).`when`(mockDAO).modifier(1, utilisateurModifie)

        val service = UtilisateurService(mockDAO)

        val résultat_obtenu = service.modifier(1, utilisateurModifie)

        val résultat_attendu = utilisateurModifie

        assertEquals(résultat_attendu, résultat_obtenu)
    }

    @Test
    fun `étant donné un utilisateur inexistant, lorsqu'on tente de le modifier, on obtient une RessourceInexistanteException`() {
        val utilisateurModifie = alice.copy(motDePasse = "newpassword123")

        Mockito.doReturn(null).`when`(mockDAO).chercherParId(999)

        val service = UtilisateurService(mockDAO)

        assertFailsWith<RessourceInexistanteException> {
            service.modifier(999, utilisateurModifie)
        }
    }

    @Test
    fun `étant donné un utilisateur, lorsqu'on tente de le supprimer, on obtient une suppression réussie`() {
        Mockito.doReturn(alice).`when`(mockDAO).chercherParId(1)

        val service = UtilisateurService(mockDAO)

        service.effacer(1)

        Mockito.verify(mockDAO).effacer(1)
    }

    @Test
    fun `étant donné un utilisateur inexistant, lorsqu'on tente de le supprimer, on obtient une RessourceInexistanteException`() {
        Mockito.doReturn(null).`when`(mockDAO).chercherParId(999)

        val service = UtilisateurService(mockDAO)

        assertFailsWith<RessourceInexistanteException> {
            service.effacer(999)
        }
    }
}