package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Réservation
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import org.springframework.jdbc.core.query
import org.springframework.jdbc.core.RowMapper
//import java.sql.Blob
import java.time.LocalDate

@Repository
class ReservationDAOImpl(private val bd: JdbcTemplate) : ReservationDAO {

    val reservationRowMapper = RowMapper<`Réservation`>  { rs, _ ->
        Réservation(
                id = rs.getInt("id"),
                utilisateurId = Utilisateur(
                    id = rs.getInt("utilisateurId"),
                    nom = "",
                    prénom = "",
                    email = "",
                    motDePasse = "",
                    téléphone = "",
                    role = Utilisateur.Role.LOCATAIRE,
                    dateCréation = LocalDate.now(),
                    sexe = Utilisateur.Sexe.HOMME,
                    scoreSatisfaction = 0.0,
                    anneeNaissance = null
                ),
                proprieteId = Propriété(
                    id = rs.getInt("proprieteId"),
                    titre = "",
                    description = "",
                    adresse = "",
                    nbChambres = 0,
                    nbSallesDeBain = 0,
                    capacitéMax = 0,
                    prixParNuit = 0.0,
                    animauxAcceptes = false,
                    photos = null,
                    equipements = emptyList(),
                    datesDisponibles = emptyList(),
                    propriétaire = Utilisateur(
                        id = 0,
                        nom = "",
                        prénom = "",
                        email = "",
                        motDePasse = "",
                        téléphone = "",
                        role = Utilisateur.Role.LOCATAIRE,
                        dateCréation = LocalDate.now(),
                        sexe = Utilisateur.Sexe.HOMME,
                        scoreSatisfaction = 0.0,
                        anneeNaissance = null
                    )
                ),
                dateArrive = rs.getDate("dateArrive").toLocalDate(),
                dateSortie = rs.getDate("dateSortie").toLocalDate(),
                dateReservation = rs.getDate("dateReservation").toLocalDate(),
                prix = rs.getDouble("prix"),
                status = Réservation.Status.valueOf(rs.getString("status"))
            )
    }
        
    
    

    override fun chercherTous(): List<Réservation> {
        return bd.query ( """
            SELECT 
                id,
                utilisateurId,
                proprieteId,
                dateArrive,
                dateSortie,
                dateReservation,
                prix,
                status
            FROM Reservation
        """,
        reservationRowMapper)
    
        }

     fun chercherParID(id: Int): Réservation? {
        return bd.query( """
            SELECT
                id, utilisateurId, proprieteId,
                dateArrive, dateSortie, dateReservation,
                prix, status
            FROM Reservation
            WHERE id = ?
        """,
        reservationRowMapper,
        id
        ).firstOrNull()
    }


    override fun creerUneReservation(reservation: Réservation): Réservation {
        val sql = """
            INSERT INTO Reservation (
                utilisateurId, proprieteId, dateArrive, dateSortie, dateReservation, prix, status
            ) VALUES (?, ?, ?, ?, ?, ?, ?)
        """
        bd.update(sql,
            reservation.utilisateurId.id,
            reservation.proprieteId.id,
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
            reservation.utilisateurId.id,
            reservation.proprieteId.id,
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

/* 
    fun chercherParStatus(status: Réservation.Status): List<Réservation> {
        val sql = """
            SELECT 
                id, utilisateurId, proprieteId, 
                dateArrive, dateSortie, dateReservation, 
                prix, status 
            FROM Reservation 
            WHERE status = ?
        """.trimIndent()
    
        return bd.query(sql, reservationRowMapper, status.name)
    }
        */

        fun chercherParStatus(status: Réservation.Status): `Réservation`?{ return null}

    override fun chercherParId(id: Int): Réservation? { return null}

   

    

    override fun ajouter(element: Réservation): Réservation? { return null}

    override fun modifier(id: Int, element: Réservation): Réservation? { return null}

    override fun effacer(id: Int) { }


/* 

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
        */
    

    
    }
    


    






