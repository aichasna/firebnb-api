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
        `Réservation`(`réponse`.getInt("id"),`réponse`.getInt("utilisateurId"),`réponse`.getInt("proprieteId"), `réponse`.getObject("dateArrive",LocalDate::class.java), `réponse`.getObject("dateSortie",LocalDate::class.java),`réponse`.getObject("dateReservation",LocalDate::class.java) , `réponse`.getDouble("prix") , Réservation.Status.valueOf(`réponse`.getString("status")))

    }
    }


/* 
    override fun chercherTous(): List<Réservation> = db.query("""
        SELECT
            r.id AS reservation_id, r.dateArrive, r.dateSortie,
            r.dateReservation, r.prix, r.status,r.propriete_id
            
            u.id AS utilisateur_id, u.nom, u.prenom,
            u.email, u.motDePasse, u.telephone, u.role,
            u.scoreSatisfaction, u.anneeNaissance,
            u.sexe, u.dateCreation,
            
            
            
        FROM Reservation r
        JOIN Utilisateur u ON r.utilisateurId = u.id
        JOIN Propriete p ON r.proprieteId = p.id
    """) { rs, _ ->
        Réservation(
            id = rs.getInt("reservation_id"),
            proprieteId = rs.getInt("proprieteId"),
            utilisateurId = Utilisateur(
                id = rs.getInt("utilisateur_id"),
                nom = rs.getString("nom"),
                prénom = rs.getString("prenom"),
                email = rs.getString("email"),
                motDePasse = rs.getString("motDePasse"),
                téléphone = rs.getString("telephone"),
                role = Utilisateur.Role.valueOf(rs.getString("role")),
                scoreSatisfaction = rs.getDouble("scoreSatisfaction"),
                anneNaissance = rs.getInt("anneeNaissance"),
                sexe = Utilisateur.Sexe.valueOf(rs.getString("sexe")),
                dateCréation = rs.getDate("dateCreation").toLocalDate()
            ),
             proprieteId = Propriété(
                id = rs.getInt("propriete_id"),
                titre = rs.getString("titre"),
                description = rs.getString("description"),
               // type = "Type placeholder",  // Remplace par une colonne appropriée si elle existe
                adresse = rs.getString("adresse"),
                nbChambres = rs.getInt("nbChambres"),
                nbSallesDeBain = rs.getInt("nbSallesDeBain"),
                capacitéMax = rs.getInt("capaciteMax"),
                prixParNuit = rs.getDouble("prixParNuit"),
                photos = null,  // A ajuster si nécessaire pour récupérer les photos
                //equipements = emptyList(),  // A ajuster si nécessaire pour récupérer les équipements
                datesDisponibles = emptyList(),  // A ajuster si nécessaire pour les dates disponibles
                animauxAcceptes = rs.getBoolean("animauxAcceptes"),
                
            
            dateArrive = rs.getDate("dateArrive").toLocalDate(),
            dateSortie = rs.getDate("dateSortie").toLocalDate(),
            dateReservation = rs.getDate("dateReservation").toLocalDate(),
            prix = rs.getDouble("prix"),
            status = Réservation.Status.valueOf(rs.getString("status"))
        )
    }
    
} p.id AS propriete_id, p.titre, p.description,
            p.adresse, p.nbChambres, p.nbSallesDeBain,
            p.capaciteMax, p.prixParNuit, p.animauxAcceptes 

            */
