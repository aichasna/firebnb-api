package crosemont.firebnb.Modeles

import org.springframework.boot.test.context.SpringBootTest
import java.time.LocalDate
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.test.assertFalse
import crosemont.firebnb.DateDisponible
import crosemont.firebnb.Propriété

@SpringBootTest
class PropriétéTests {

    @Test
    fun `étant donné que la propriété est correctement initialisée, lorsque les champs sont vérifiés, on obtient les valeurs attendues`() {
        val propriétaire = Utilisateur(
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

        val propriété = Propriété(
            id = 1,
            titre = "Maison de rêve",
            description = "Une maison spacieuse avec vue sur la mer.",
            adresse = "123 Rue des Lilas",
            nbChambres = 4,
            nbSallesDeBain = 2,
            capacitéMax = 8,
            prixParNuit = 200.0,
            photos = listOf("photo1.jpg", "photo2.jpg"),
            equipements = listOf("Piscine", "WiFi"),
            datesDisponibles = listOf(
                DateDisponible(
                    dateDebut = LocalDate.of(2024, 1, 1),
                    dateFin = LocalDate.of(2024, 1, 15)
                )
            ),
            animauxAcceptes = true,
            propriétaire = propriétaire
        )

        assertEquals(1, propriété.id)
        assertEquals("Maison de rêve", propriété.titre)
        assertEquals("123 Rue des Lilas", propriété.adresse)
        assertEquals(4, propriété.nbChambres)
        assertTrue(propriété.animauxAcceptes)
        assertEquals("Piscine", propriété.equipements[0])
        assertEquals(LocalDate.of(2024, 1, 1), propriété.datesDisponibles?.get(0)?.dateDebut)
    }

    @Test
    fun `étant donné que les champs optionnels sont vides ou nuls, lorsque la propriété est créée, on obtient un objet valide`() {
        val propriétaire = Utilisateur(
            id = 2,
            nom = "Alice",
            prénom = "Smith",
            email = "alicesmith@example.com",
            motDePasse = "securepassword",
            téléphone = "9876543210",
            role = Utilisateur.Role.PROPRIÉTAIRE,
            scoreSatisfaction = 5.0,
            anneeNaissance = 1990,
            sexe = Utilisateur.Sexe.FEMME,
            dateCréation = LocalDate.of(2023, 5, 1)
        )

        val propriété = Propriété(
            id = 2,
            titre = "Appartement Moderne",
            description = "Un appartement élégant en plein centre-ville.",
            adresse = "456 Avenue des Roses",
            nbChambres = 2,
            nbSallesDeBain = 1,
            capacitéMax = 4,
            prixParNuit = 150.0,
            photos = null,
            equipements = emptyList(),
            datesDisponibles = null,
            animauxAcceptes = false,
            propriétaire = propriétaire
        )

        assertNull(propriété.photos)
        assertTrue(propriété.equipements.isEmpty())
        assertNull(propriété.datesDisponibles)
        assertFalse(propriété.animauxAcceptes)
        assertEquals(150.0, propriété.prixParNuit)
    }

    @Test
    fun `étant donné une liste de dates disponibles, lorsque la propriété est initialisée, on obtient la liste attendue`() {
        val datesDisponibles = listOf(
            DateDisponible(
                dateDebut = LocalDate.of(2024, 2, 1),
                dateFin = LocalDate.of(2024, 2, 10)
            ),
            DateDisponible(
                dateDebut = LocalDate.of(2024, 3, 1),
                dateFin = LocalDate.of(2024, 3, 15)
            )
        )

        val propriété = Propriété(
            id = 3,
            titre = "Chalet Montagnard",
            description = "Un chalet confortable dans les Alpes.",
            adresse = "789 Rue des Sapins",
            nbChambres = 3,
            nbSallesDeBain = 2,
            capacitéMax = 6,
            prixParNuit = 300.0,
            photos = listOf("chalet1.jpg"),
            equipements = listOf("Cheminée", "Sauna"),
            datesDisponibles = datesDisponibles,
            animauxAcceptes = true,
            propriétaire = Utilisateur(
                id = 3,
                nom = "Bob",
                prénom = "Marley",
                email = "bobmarley@example.com",
                motDePasse = "securepassword",
                téléphone = "5551234567",
                role = Utilisateur.Role.PROPRIÉTAIRE,
                scoreSatisfaction = 4.9,
                anneeNaissance = 1980,
                sexe = Utilisateur.Sexe.HOMME,
                dateCréation = LocalDate.of(2021, 6, 1)
            )
        )

        assertEquals(2, propriété.datesDisponibles?.size)
        assertEquals(LocalDate.of(2024, 2, 1), propriété.datesDisponibles?.get(0)?.dateDebut)
        assertEquals(LocalDate.of(2024, 3, 15), propriété.datesDisponibles?.get(1)?.dateFin)
    }

    @Test
    fun `étant donné qu'une propriété est créée, lorsque les équipements sont vérifiés, on obtient les équipements attendus`() {
        val propriété = Propriété(
            id = 4,
            titre = "Villa Luxueuse",
            description = "Une villa avec piscine privée et vue sur la mer.",
            adresse = "101 Côte d'Azur",
            nbChambres = 5,
            nbSallesDeBain = 4,
            capacitéMax = 10,
            prixParNuit = 500.0,
            photos = listOf("villa1.jpg", "villa2.jpg"),
            equipements = listOf("WiFi", "Piscine", "Jacuzzi"),
            datesDisponibles = emptyList(),
            animauxAcceptes = true,
            propriétaire = Utilisateur(
                id = 4,
                nom = "Sophia",
                prénom = "Loren",
                email = "sophialoren@example.com",
                motDePasse = "securepassword",
                téléphone = "1239876543",
                role = Utilisateur.Role.PROPRIÉTAIRE,
                scoreSatisfaction = 4.7,
                anneeNaissance = 1975,
                sexe = Utilisateur.Sexe.FEMME,
                dateCréation = LocalDate.of(2020, 8, 1)
            )
        )

        assertEquals(3, propriété.equipements.size)
        assertTrue(propriété.equipements.contains("Piscine"))
        assertFalse(propriété.equipements.contains("Climatisation"))
    }

}