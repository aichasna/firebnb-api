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

    val reservationRowMapper = RowMapper<Réservation> { rs, _ ->
        Réservation(
            id = rs.getInt("reservationId"),
            locataire = Utilisateur(
                id = rs.getInt("utilisateurId"),
                nom = rs.getString("nomUtilisateur"),
                prénom = rs.getString("prenomUtilisateur"),
                email = rs.getString("emailUtilisateur"),
                motDePasse = rs.getString("motDePasseUtilisateur"),
                téléphone = rs.getString("telephoneUtilisateur"),
                role = Utilisateur.Role.valueOf(rs.getString("roleUtilisateur")),
                scoreSatisfaction = rs.getDouble("scoreSatisfactionUtilisateur"),
                anneeNaissance = rs.getInt("anneeNaissanceUtilisateur"),
                sexe = Utilisateur.Sexe.valueOf(rs.getString("sexeUtilisateur")),
                dateCréation = rs.getDate("dateCreationUtilisateur").toLocalDate()
            ),
            propriété = Propriété(
                id = rs.getInt("proprieteId"),
                titre = rs.getString("titrePropriete"),
                description = rs.getString("descriptionPropriete"),
                adresse = rs.getString("adressePropriete"),
                nbChambres = rs.getInt("nbChambresPropriete"),
                nbSallesDeBain = rs.getInt("nbSallesDeBainPropriete"),
                capacitéMax = rs.getInt("capaciteMaxPropriete"),
                prixParNuit = rs.getDouble("prixParNuitPropriete"),
                animauxAcceptes = rs.getBoolean("animauxAcceptesPropriete"),
                photos = emptyList(),
                equipements = emptyList(),
                datesDisponibles = emptyList(),
                propriétaire = Utilisateur(
                    id = rs.getInt("proprietaireId"),
                    nom = rs.getString("nomProprietaire"),
                    prénom = rs.getString("prenomProprietaire"),
                    email = rs.getString("emailProprietaire"),
                    motDePasse = rs.getString("motDePasseProprietaire"),
                    téléphone = rs.getString("telephoneProprietaire"),
                    role = Utilisateur.Role.valueOf(rs.getString("roleProprietaire")),
                    scoreSatisfaction = rs.getDouble("scoreSatisfactionProprietaire"),
                    anneeNaissance = rs.getInt("anneeNaissanceProprietaire"),
                    sexe = Utilisateur.Sexe.valueOf(rs.getString("sexeProprietaire")),
                    dateCréation = rs.getDate("dateCreationProprietaire").toLocalDate()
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
        val sql = """
            SELECT 
                r.id AS reservationId,
                r.dateArrive AS dateArrive,
                r.dateSortie AS dateSortie,
                r.dateReservation AS dateReservation,
                r.prix AS prix,
                r.status AS status,
                u.id AS utilisateurId,
                u.nom AS nomUtilisateur,
                u.prenom AS prenomUtilisateur,
                u.email AS emailUtilisateur,
                u.motDePasse AS motDePasseUtilisateur,
                u.telephone AS telephoneUtilisateur,
                u.role AS roleUtilisateur,
                u.scoreSatisfaction AS scoreSatisfactionUtilisateur,
                u.anneeNaissance AS anneeNaissanceUtilisateur,
                u.sexe AS sexeUtilisateur,
                u.dateCreation AS dateCreationUtilisateur,
                p.id AS proprieteId,
                p.titre AS titrePropriete,
                p.description AS descriptionPropriete,
                p.adresse AS adressePropriete,
                p.nbChambres AS nbChambresPropriete,
                p.nbSallesDeBain AS nbSallesDeBainPropriete,
                p.capaciteMax AS capaciteMaxPropriete,
                p.prixParNuit AS prixParNuitPropriete,
                p.animauxAcceptes AS animauxAcceptesPropriete,
                pr.id AS proprietaireId,
                pr.nom AS nomProprietaire,
                pr.prenom AS prenomProprietaire,
                pr.email AS emailProprietaire,
                pr.motDePasse AS motDePasseProprietaire,
                pr.telephone AS telephoneProprietaire,
                pr.role AS roleProprietaire,
                pr.scoreSatisfaction AS scoreSatisfactionProprietaire,
                pr.anneeNaissance AS anneeNaissanceProprietaire,
                pr.sexe AS sexeProprietaire,
                pr.dateCreation AS dateCreationProprietaire
            FROM 
                Reservation r
            JOIN 
                Utilisateur u ON r.utilisateurId = u.id
            JOIN 
                Propriete p ON r.proprieteId = p.id
            JOIN 
                Utilisateur pr ON p.utilisateurId = pr.id
        """
        return bd.query(sql, reservationRowMapper)
    }
    
    
    

    fun chercherParID(id: Int): Réservation? {
        val sql = """
            SELECT 
                r.id AS reservationId,
                r.utilisateurId AS utilisateurId,
                r.proprieteId AS proprieteId,
                r.dateArrive AS dateArrive,
                r.dateSortie AS dateSortie,
                r.dateReservation AS dateReservation,
                r.prix AS prix,
                r.status AS status,
                u.id AS utilisateurId,
                u.nom AS nomUtilisateur,
                u.prenom AS prenomUtilisateur,
                u.email AS emailUtilisateur,
                u.motDePasse AS motDePasseUtilisateur,
                u.telephone AS telephoneUtilisateur,
                u.role AS roleUtilisateur,
                u.scoreSatisfaction AS scoreSatisfactionUtilisateur,
                u.anneeNaissance AS anneeNaissanceUtilisateur,
                u.sexe AS sexeUtilisateur,
                u.dateCreation AS dateCreationUtilisateur,
                p.id AS proprieteId,
                p.titre AS titrePropriete,
                p.description AS descriptionPropriete,
                p.adresse AS adressePropriete,
                p.nbChambres AS nbChambresPropriete,
                p.nbSallesDeBain AS nbSallesDeBainPropriete,
                p.capaciteMax AS capaciteMaxPropriete,
                p.prixParNuit AS prixParNuitPropriete,
                p.animauxAcceptes AS animauxAcceptesPropriete,
                pr.id AS proprietaireId,
                pr.nom AS nomProprietaire,
                pr.prenom AS prenomProprietaire,
                pr.email AS emailProprietaire,
                pr.motDePasse AS motDePasseProprietaire,
                pr.telephone AS telephoneProprietaire,
                pr.role AS roleProprietaire,
                pr.scoreSatisfaction AS scoreSatisfactionProprietaire,
                pr.anneeNaissance AS anneeNaissanceProprietaire,
                pr.sexe AS sexeProprietaire,
                pr.dateCreation AS dateCreationProprietaire
            FROM 
                Reservation r
            JOIN 
                Utilisateur u ON r.utilisateurId = u.id
            JOIN 
                Propriete p ON r.proprieteId = p.id
            JOIN 
                Utilisateur pr ON p.utilisateurId = pr.id
            WHERE 
                r.id = ?
        """
        return bd.query(sql, reservationRowMapper, id).firstOrNull()
    }
    


    override fun creerUneReservation(reservation: Réservation): Réservation {
        val sql = """
            INSERT INTO Reservation (utilisateurId, proprieteId, dateArrive, dateSortie, dateReservation, prix, status)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """
        bd.update(
            sql,
            reservation.locataire.id,
            reservation.propriété.id,
            reservation.dateArrive,
            reservation.dateSortie,
            reservation.dateReservation,
            reservation.prix,
            reservation.status.name
        )
        val generatedId = bd.queryForObject("SELECT LAST_INSERT_ID()", Int::class.java)!!
        return reservation.copy(id = generatedId)
    }
    
    

    override fun modifierUneReservation(id: Int, reservation: Réservation): Réservation {
        val sql = """
            UPDATE Reservation
            SET utilisateurId = ?, proprieteId = ?, dateArrive = ?, dateSortie = ?, dateReservation = ?, prix = ?, status = ?
            WHERE id = ?
        """
        bd.update(
            sql,
            reservation.locataire.id,
            reservation.propriété.id,
            reservation.dateArrive,
            reservation.dateSortie,
            reservation.dateReservation,
            reservation.prix,
            reservation.status.name,
            id
        )
        return reservation.copy(id = id)
    }
    
    

    override fun effacerUneReservation(id: Int) {
        val sql = "DELETE FROM Reservation WHERE id = ?"
        bd.update(sql, id)
    }



        override fun chercherParStatus(status: String): List<Réservation>? {
            val sql = """
                SELECT 
                    r.id AS reservationId,
                    r.dateArrive AS dateArrive,
                    r.dateSortie AS dateSortie,
                    r.dateReservation AS dateReservation,
                    r.prix AS prix,
                    r.status AS status,
                    u.id AS utilisateurId,
                    u.nom AS nomUtilisateur,
                    u.prenom AS prenomUtilisateur,
                    u.email AS emailUtilisateur,
                    u.motDePasse AS motDePasseUtilisateur,
                    u.telephone AS telephoneUtilisateur,
                    u.role AS roleUtilisateur,
                    u.scoreSatisfaction AS scoreSatisfactionUtilisateur,
                    u.anneeNaissance AS anneeNaissanceUtilisateur,
                    u.sexe AS sexeUtilisateur,
                    u.dateCreation AS dateCreationUtilisateur,
                    p.id AS proprieteId,
                    p.titre AS titrePropriete,
                    p.description AS descriptionPropriete,
                    p.adresse AS adressePropriete,
                    p.nbChambres AS nbChambresPropriete,
                    p.nbSallesDeBain AS nbSallesDeBainPropriete,
                    p.capaciteMax AS capaciteMaxPropriete,
                    p.prixParNuit AS prixParNuitPropriete,
                    p.animauxAcceptes AS animauxAcceptesPropriete,
                    pr.id AS proprietaireId,
                    pr.nom AS nomProprietaire,
                    pr.prenom AS prenomProprietaire,
                    pr.email AS emailProprietaire,
                    pr.motDePasse AS motDePasseProprietaire,
                    pr.telephone AS telephoneProprietaire,
                    pr.role AS roleProprietaire,
                    pr.scoreSatisfaction AS scoreSatisfactionProprietaire,
                    pr.anneeNaissance AS anneeNaissanceProprietaire,
                    pr.sexe AS sexeProprietaire,
                    pr.dateCreation AS dateCreationProprietaire
                FROM 
                    Reservation r
                JOIN 
                    Utilisateur u ON r.utilisateurId = u.id
                JOIN 
                    Propriete p ON r.proprieteId = p.id
                JOIN 
                    Utilisateur pr ON p.utilisateurId = pr.id
                WHERE 
                    r.status = ?
            """
            return bd.query(sql, reservationRowMapper, status)
        }
        
        

 override fun chercherParId(id: Int): Réservation? { return null}

   

    

    override fun ajouter(element: Réservation): Réservation? { return null}

    override fun modifier(id: Int, element: Réservation): Réservation? { return null}

    override fun effacer(id: Int) { }

    

   

    

    

    
    

    
    }

    


    






