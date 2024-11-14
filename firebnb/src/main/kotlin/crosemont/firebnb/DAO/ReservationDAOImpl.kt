package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import org.springframework.jdbc.core.query
//import java.sql.Blob
import java.time.LocalDate

@Repository
class ReservationDAOImpl(private val bd: JdbcTemplate) : ReservationDAO {

    override fun chercherTous(): List<`Réservation`> = bd.query("SELECT id,utilisateurId,proprieteId, dateArrive,dateSortie, dateReservation, prix, status FROM Reservation  "){
        réponse, _ ->
        `Réservation`(`réponse`.getInt("id"),
        `réponse`.getInt("utilisateurId"),
        `réponse`.getInt("proprieteId"), 
        `réponse`.getObject("dateArrive",LocalDate::class.java), 
        `réponse`.getObject("dateSortie",LocalDate::class.java),
        `réponse`.getObject("dateReservation",LocalDate::class.java) ,
         `réponse`.getDouble("prix") ,
          Réservation.Status.valueOf(`réponse`.getString("status")))
    }

    override fun chercherParID(id: Int): Réservation? = bd.query(
    "SELECT id,utilisateurId,proprieteId, dateArrive,dateSortie, dateReservation, prix, status FROM Reservation   WHERE id = ?", id
) { réponse, _ ->
    `Réservation`(`réponse`.getInt("id"),
    `réponse`.getInt("utilisateurId"),
    `réponse`.getInt("proprieteId"), 
    `réponse`.getObject("dateArrive",LocalDate::class.java), 
    `réponse`.getObject("dateSortie",LocalDate::class.java),
    `réponse`.getObject("dateReservation",LocalDate::class.java) ,
     `réponse`.getDouble("prix") ,
      Réservation.Status.valueOf(`réponse`.getString("status")))
}.firstOrNull()


    override fun chercherParId(id: Int): Réservation? { return null}


    override fun creerUneReservation(reservation: Réservation): Réservation {
        val sql = """
            INSERT INTO Reservation (utilisateurId, proprieteId, dateArrive, dateSortie, dateReservation, prix, status)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """
        bd.update(sql,
            reservation.utilisateurId,
            reservation.proprieteId,
            reservation.dateArrive,
            reservation.dateSortie,
            reservation.dateReservation,
            reservation.prix,
            reservation.status.name
        )
        
        return reservation
    }


    override fun modifierUneReservation(id: Int, reservation: Réservation): Réservation {
        val sql = """
            UPDATE Reservation SET 
                utilisateurId = ?, 
                proprieteId = ?, 
                dateArrive = ?, 
                dateSortie = ?, 
                dateReservation = ?, 
                prix = ?, 
                status = ? 
            WHERE id = ?
        """
        bd.update(sql,
            reservation.utilisateurId,
            reservation.proprieteId,
            reservation.dateArrive,
            reservation.dateSortie,
            reservation.dateReservation,
            reservation.prix,
            reservation.status.name,
            id
        )
        return reservation
    }

    override fun effacerUneReservation(id: Int) {
        val sql = "DELETE FROM Reservation WHERE id = ?"
        bd.update(sql, id)
    }

    fun chercherParStatus(status: Réservation.Status): List<Réservation> {
        return bd.query(
            "SELECT id, utilisateurId, proprieteId, dateArrive, dateSortie, dateReservation, prix, status FROM Reservation WHERE status = ?",
            status.name
        ) { réponse, _ ->
            Réservation(
                réponse.getInt("id"),
                réponse.getInt("utilisateurId"),
                réponse.getInt("proprieteId"),
                réponse.getObject("dateArrive", LocalDate::class.java),
                réponse.getObject("dateSortie", LocalDate::class.java),
                réponse.getObject("dateReservation", LocalDate::class.java),
                réponse.getDouble("prix"),
                Réservation.Status.valueOf(réponse.getString("status"))
            )
        }
    }
    

    
    }
    


    






