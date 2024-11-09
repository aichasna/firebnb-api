package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Modeles.Reservation

import crosemont.firebnb.DAO.UtilisateursDAO
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import org.springframework.context.annotation.Primary
import java.time.LocalDate

@Repository
@Primary
class UtilisateursDAOImpl(private val db: JdbcTemplate) : UtilisateursDAO {

    override fun chercherTous(): List<Utilisateur> = db.query("SELECT * FROM Utilisateurs") { resultat, _ ->
        Utilisateur(
            id = resultat.getInt("id"),
            nom = resultat.getString("nom"),
            prénom = resultat.getString("prenom"),
            email = resultat.getString("email"),
            motDePasse = resultat.getString("motDePasse"),
            téléphone = resultat.getString("telephone"),
            role = Utilisateur.Role.valueOf(resultat.getString("role")),
            scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
            anneNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
            sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
            dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
        )
    }

    override fun chercherParId(id: Int): Utilisateur? {
        return db.query("SELECT * FROM Utilisateurs WHERE id = ?", arrayOf(id)) { resultat, _ ->
            Utilisateur(
                id = resultat.getInt("id"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            )
        }.firstOrNull()
    }

    override fun ajouter(utilisateur: Utilisateur): Utilisateur? {
        val rowsAffected = db.update(
            """
            INSERT INTO Utilisateurs (nom, prenom, email, motDePasse, telephone, role, scoreSatisfaction, anneeNaissance, sexe, dateCreation) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """,
            utilisateur.nom, utilisateur.prénom, utilisateur.email, utilisateur.motDePasse,
            utilisateur.téléphone, utilisateur.role.name, utilisateur.scoreSatisfaction,
            utilisateur.anneNaissance, utilisateur.sexe.name, utilisateur.dateCréation
        )
        return if (rowsAffected > 0) utilisateur else null
    }

    override fun modifier(id: Int, utilisateurModifié: Utilisateur): Utilisateur? {
        val rowsAffected = db.update(
            """
            UPDATE Utilisateurs SET nom = ?, prenom = ?, email = ?, motDePasse = ?, 
            telephone = ?, role = ?, scoreSatisfaction = ?, anneeNaissance = ?, sexe = ?, dateCreation = ?
            WHERE id = ?
            """,
            utilisateurModifié.nom, utilisateurModifié.prénom, utilisateurModifié.email,
            utilisateurModifié.motDePasse, utilisateurModifié.téléphone, utilisateurModifié.role.name,
            utilisateurModifié.scoreSatisfaction, utilisateurModifié.anneNaissance,
            utilisateurModifié.sexe.name, utilisateurModifié.dateCréation, id
        )
        return if (rowsAffected > 0) utilisateurModifié else null
    }

    override fun effacer(id: Int) {
        db.update("DELETE FROM Utilisateurs WHERE id = ?", id)
    }

    override fun chercherParRole(role : String): Utilisateur?{
      return db.query("SELECT * FROM Utilisateurs WHERE role = ?", arrayOf(role)) { resultat, _ ->
            Utilisateur(
                id = resultat.getInt("id"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            )
        }.firstOrNull()
    }

    fun chercherReservationsParUtilisateur(idUtilisateur : Int):List<Reservation> {
        ("SELECT * FROM Reservations WHERE idUtilisateur = ?", arrayOf(idUtilisateur)) { resultat, _ ->
            Reservation(
                id = resultat.getInt("id"),
                idUtilisateur = resultat.getInt("idUtilisateur"),
                dateDebut = resultat.getObject("dateDebut", LocalDate::class.java),
                dateFin = resultat.getObject("dateFin", LocalDate::class.java),
                statut = resultat.getString("statut")
            )
        }
    }

    override fun chercherUneReservationParUtilisateur(idUtilisateur: Int, idReservation :Int ): Reservation? {
        return db.query("SELECT * FROM Reservations WHERE idUtilisateur = ? AND idReservation = ? LIMIT 1", arrayOf(idUtilisateur,idReservation)) { resultat, _ ->
            Reservation(
                id = resultat.getInt("id"),
                idUtilisateur = resultat.getInt("idUtilisateur"),
                dateDebut = resultat.getObject("dateDebut", LocalDate::class.java),
                dateFin = resultat.getObject("dateFin", LocalDate::class.java),
                statut = resultat.getString("statut" )
            )
        }.firstOrNull()
    }
}
