package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Utilisateur
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.fail

class UtilisateurConstructeurTests {

	@Test
	fun `Étant donné une liste Selim, lorsqu'on instancie un Joueur avec ce prénom valide, on obtient le prénom`(){
		val joueur = Joueur(1, "Selim")
		val résultat_obtenu = joueur.prenom
		
		assertEquals( "Selim", résultat_obtenu )
	}
}l