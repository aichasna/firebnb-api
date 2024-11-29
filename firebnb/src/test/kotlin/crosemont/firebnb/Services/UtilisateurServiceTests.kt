package crosemont.firebnb.Services

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.fail
import kotlin.test.Test

import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.junit.jupiter.api.extension.ExtendWith

import crosemont.firebnb.DAO.UtilisateursDAO
import crosemont.firebnb.Modeles.*

import crosemont.firebnb.Controleurs.Exceptions

@ExtendWith(MockitoExtension::class)
class UtilisateursServiceTests {

	@Mock
	lateinit var mockDAO : JoueursDAO

	val alice = Joueur(id=1,
					   prenom="Alice",
					   cours=listOf(Cours("420-G66", "Service d'échange de données")),
					   sports=listOf("basketball", "soccer"),
					   instruments=listOf("flute"),
					   aliments=listOf("pizza"),
					   series=listOf("Game of Throne", "X Files"))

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
	fun `étant donné un joueur d'ID 1 lorsqu'on cherche le joueur par ID, on obtient le Joueur complet`(){
		Mockito.doReturn( alice ).`when`( mockDAO ).chercherParId( 1 )
		val cobaye = JoueursService( mockDAO )

		val résultat_obtenu = cobaye.obtenirJoueurParId( 1 )

		val résultat_attendu = alice
		
		assertEquals( résultat_attendu, résultat_obtenu )
	}

	@Test
	fun `étant donné une banque de joueurs, lorsqu'on cherche un joueur avec un identifiant non existant, on obtient une RessourceInexistanteException`(){
		Mockito.doReturn( null ).`when`( mockDAO ).chercherParId( 2 )

		val cobaye = JoueursService( mockDAO )

		assertFailsWith( RessourceInexistanteException::class ) {
			cobaye.obtenirJoueurParId( 2 )
		}
	}
}


