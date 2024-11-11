package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import java.sql.Blob
import java.time.LocalDate

@Repository
class ReservationDAOImpl(private val db: JdbcTemplate) : ReservationDAO {

    override fun chercherTous(): List<Réservation> {
        return emptyList()
    }

}
    