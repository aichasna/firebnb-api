package crosemont.firebnb.DAO
import crosemont.firebnb.Propriété
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Modeles.Réservation
import java.sql.ResultSet
import crosemont.firebnb.DAO.UtilisateursDAO
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.stereotype.Repository
import org.springframework.context.annotation.Primary
import java.time.LocalDate

@Repository
@Primary
class UtilisateursDAOImpl(private val db: JdbcTemplate) : UtilisateursDAO {
    private val utilisateurMapper = RowMapper<Utilisateur> { resultat: ResultSet, _ ->
        Utilisateur(
            id = resultat.getInt("id"),
            nom = resultat.getString("nom"),
            prénom = resultat.getString("prenom"),
            email = resultat.getString("email"),
            motDePasse = resultat.getString("motDePasse"),
            téléphone = resultat.getString("telephone"),
            role = Utilisateur.Role.valueOf(resultat.getString("role")),
            scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
            anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
            sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
            dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
        )
    }
    override fun chercherTous(): List<Utilisateur> = db.query("SELECT * FROM Utilisateur") { resultat, _ ->
        Utilisateur(
            id = resultat.getInt("id"),
            nom = resultat.getString("nom"),
            prénom = resultat.getString("prenom"),
            email = resultat.getString("email"),
            motDePasse = resultat.getString("motDePasse"),
            téléphone = resultat.getString("telephone"),
            role = Utilisateur.Role.valueOf(resultat.getString("role")),
            scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
            anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
            sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
            dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
        )
    }

    override fun chercherParId(id: Int): Utilisateur? {
        return db.query("SELECT * FROM Utilisateur WHERE id = ?", arrayOf(id)) { resultat, _ ->
            Utilisateur(
                id = resultat.getInt("id"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            )
        }.firstOrNull()
    }
    override fun chercherParEmail(email: String): Utilisateur? {
        return db.query("SELECT * FROM Utilisateur WHERE email = ?", arrayOf(email)) { resultat, _ ->
            Utilisateur(
                id = resultat.getInt("id"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            )
        }.firstOrNull()
    } 
    override fun ajouter(utilisateur: Utilisateur): Utilisateur? {
        val rowsAffected = db.update(
            """
            INSERT INTO Utilisateur (nom, prenom, email, motDePasse, telephone, role, scoreSatisfaction, anneeNaissance, sexe, dateCreation) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """,
            utilisateur.nom, utilisateur.prénom, utilisateur.email, utilisateur.motDePasse,
            utilisateur.téléphone, utilisateur.role.name, utilisateur.scoreSatisfaction,
            utilisateur.anneeNaissance, utilisateur.sexe.name, utilisateur.dateCréation
        )
        return if (rowsAffected > 0) utilisateur else null
    }

    override fun modifier(id: Int, utilisateurModifié: Utilisateur): Utilisateur? {
        val rowsAffected = db.update(
            """
            UPDATE Utilisateur SET nom = ?, prenom = ?, email = ?, motDePasse = ?, 
            telephone = ?, role = ?, scoreSatisfaction = ?, anneeNaissance = ?, sexe = ?, dateCreation = ?
            WHERE id = ?
            """,
            utilisateurModifié.nom, utilisateurModifié.prénom, utilisateurModifié.email,
            utilisateurModifié.motDePasse, utilisateurModifié.téléphone, utilisateurModifié.role.name,
            utilisateurModifié.scoreSatisfaction, utilisateurModifié.anneeNaissance,
            utilisateurModifié.sexe.name, utilisateurModifié.dateCréation, id
        )
        return if (rowsAffected > 0) utilisateurModifié else null
    }

    override fun effacer(id: Int) {
        db.update("DELETE FROM Utilisateur WHERE id = ?", id)
    }

    override fun chercherParRole(role : String): List<Utilisateur> {
        return db.query("SELECT * FROM Utilisateur WHERE role = ?", arrayOf(role)) { resultat, _ ->
            Utilisateur(
                id = resultat.getInt("id"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            )
        }
    }

    override fun chercherReservationsParUtilisateur(idUtilisateur: Int): List<Réservation> {
        var reservations = mutableListOf<Réservation>()
        db.query(
            """SELECT 
                r.id AS reservationId, 
                p.id AS proprieteId,
	            r.utilisateurId as locataireId,
                p.utilisateurId as proprietaireId,
                r.dateArrive AS dateArrive,
                r.dateSortie AS dateSortie,
                r.dateReservation AS dateReservation,
                r.prix AS prix,
                r.status AS status
                FROM Reservation AS r
                JOIN Utilisateur u ON r.utilisateurId = u.id 
                JOIN Propriete p ON r.proprieteId = p.id 
                WHERE r.utilisateurId = ?""",
            arrayOf(idUtilisateur)
        ) { resultat, _ ->

            val idLocataire = resultat.getInt("locataireId")
            val idProprietaire = resultat.getInt("proprietaireId")
            val idPropriete = resultat.getInt("proprieteId")
            val idReservation = resultat.getInt("reservationId")
        
        val locataire = db.queryForObject("SELECT * FROM Utilisateur WHERE id = ?", arrayOf(idLocataire)) { resultat, _ ->
                Utilisateur(
                    id = resultat.getInt("id"),
                    nom = resultat.getString("nom"),
                    prénom = resultat.getString("prenom"),
                    email = resultat.getString("email"),
                    motDePasse = resultat.getString("motDePasse"),
                    téléphone = resultat.getString("telephone"),
                    role = Utilisateur.Role.valueOf(resultat.getString("role")),
                    scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                    anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                    sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                    dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
                )
            }
            val lePropriétaire  = db.queryForObject("SELECT * FROM Utilisateur WHERE id = ?", arrayOf(idProprietaire)) { resultat, _ ->
                Utilisateur(
                    id = resultat.getInt("id"),
                    nom = resultat.getString("nom"),
                    prénom = resultat.getString("prenom"),
                    email = resultat.getString("email"),
                    motDePasse = resultat.getString("motDePasse"),
                    téléphone = resultat.getString("telephone"),
                    role = Utilisateur.Role.valueOf(resultat.getString("role")),
                    scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                    anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                    sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                    dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
                )
            }
            val propriete = db.queryForObject("SELECT * FROM Propriete WHERE id = ?", arrayOf(idPropriete)) { resultat, _ ->
                Propriété(
                    id = resultat.getInt("id"),
                    titre = resultat.getString("titre"),
                    description = resultat.getString("description"),
                    adresse = resultat.getString("adresse"),
                    nbChambres = resultat.getInt("nbChambres"),
                    nbSallesDeBain = resultat.getInt("nbSallesDeBain"),
                    capacitéMax = resultat.getInt("capaciteMax"),
                    prixParNuit = resultat.getDouble("prixParNuit"),
                    photos = emptyList(),
                    equipements = emptyList(),
                    datesDisponibles = emptyList(),
                    animauxAcceptes = resultat.getBoolean("animauxAcceptes"),
                    propriétaire = lePropriétaire!!
                )
                }
            
            if(locataire!=null && propriete!=null){
                reservations.add(
                    Réservation(
                        id = resultat.getInt("reservationId"),
                        locataire,
                        propriete,
                        dateArrive = resultat.getObject("dateArrive", LocalDate::class.java),
                        dateSortie = resultat.getObject("dateSortie", LocalDate::class.java),
                        dateReservation = resultat.getObject("dateReservation", LocalDate::class.java),
                        prix = resultat.getDouble("prix"),
                        status = Réservation.Status.valueOf(resultat.getString("status").uppercase())
                    )
                )
            }}
        return reservations
    }

    override fun chercherUneReservationParUtilisateur(idUtilisateur: Int, idReservation :Int ): Réservation? {
        var reservations = mutableListOf<Réservation>()
         db.query(
                """SELECT 
                    r.id AS reservationId, 
                    p.id AS proprieteId,
                    r.utilisateurId as locataireId,
                    p.utilisateurId as proprietaireId,
                    r.dateArrive AS dateArrive,
                    r.dateSortie AS dateSortie,
                    r.dateReservation AS dateReservation,
                    r.prix AS prix,
                    r.status AS status
                    FROM Reservation AS r
                    JOIN Utilisateur u ON r.utilisateurId = u.id 
                    JOIN Propriete p ON r.proprieteId = p.id 
                    WHERE (r.utilisateurId = ? OR p.utilisateurId = ?) AND r.id = ? """,
            arrayOf(idUtilisateur, idUtilisateur, idReservation)
        ) { resultat, _ ->

            val idLocataire = resultat.getInt("locataireId")
            val idProprietaire = resultat.getInt("proprietaireId")
            val idPropriete = resultat.getInt("proprieteId")
        
        val locataire = db.queryForObject("SELECT * FROM Utilisateur WHERE id = ?", arrayOf(idLocataire)) { resultat, _ ->
                Utilisateur(
                    id = resultat.getInt("id"),
                    nom = resultat.getString("nom"),
                    prénom = resultat.getString("prenom"),
                    email = resultat.getString("email"),
                    motDePasse = resultat.getString("motDePasse"),
                    téléphone = resultat.getString("telephone"),
                    role = Utilisateur.Role.valueOf(resultat.getString("role")),
                    scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                    anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                    sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                    dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
                )
            }
            val lePropriétaire  = db.queryForObject("SELECT * FROM Utilisateur WHERE id = ?", arrayOf(idProprietaire)) { resultat, _ ->
                Utilisateur(
                    id = resultat.getInt("id"),
                    nom = resultat.getString("nom"),
                    prénom = resultat.getString("prenom"),
                    email = resultat.getString("email"),
                    motDePasse = resultat.getString("motDePasse"),
                    téléphone = resultat.getString("telephone"),
                    role = Utilisateur.Role.valueOf(resultat.getString("role")),
                    scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                    anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                    sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe")),
                    dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
                )
            }
            val propriete = db.queryForObject("SELECT * FROM Propriete WHERE id = ?", arrayOf(idPropriete)) { resultat, _ ->
                Propriété(
                    id = resultat.getInt("id"),
                    titre = resultat.getString("titre"),
                    description = resultat.getString("description"),
                    adresse = resultat.getString("adresse"),
                    nbChambres = resultat.getInt("nbChambres"),
                    nbSallesDeBain = resultat.getInt("nbSallesDeBain"),
                    capacitéMax = resultat.getInt("capaciteMax"),
                    prixParNuit = resultat.getDouble("prixParNuit"),
                    photos = emptyList(),
                    equipements = emptyList(),
                    datesDisponibles = emptyList(),
                    animauxAcceptes = resultat.getBoolean("animauxAcceptes"),
                    propriétaire = lePropriétaire!!
                )
            }
            
                if(locataire!=null && propriete!=null){
                    reservations.add(
                        Réservation(
                            id = resultat.getInt("reservationId"),
                            locataire,
                            propriete,
                            dateArrive = resultat.getObject("dateArrive", LocalDate::class.java),
                            dateSortie = resultat.getObject("dateSortie", LocalDate::class.java),
                            dateReservation = resultat.getObject("dateReservation", LocalDate::class.java),
                            prix = resultat.getDouble("prix"),
                            status = Réservation.Status.valueOf(resultat.getString("status").uppercase())
                        )
                    )
                }}
            return reservations.firstOrNull()
        }




}
