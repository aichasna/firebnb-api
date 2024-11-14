package crosemont.firebnb.DAO
import crosemont.firebnb.Modeles.Propriété
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Modeles.Réservation

import crosemont.firebnb.DAO.UtilisateursDAO
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import org.springframework.context.annotation.Primary
import java.time.LocalDate

@Repository
@Primary
class UtilisateursDAOImpl(private val db: JdbcTemplate) : UtilisateursDAO {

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
                    type = "Maison",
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
                        dateArrivée = resultat.getObject("dateArrive", LocalDate::class.java),
                        dateDépart = resultat.getObject("dateSortie", LocalDate::class.java),
                        dateRéservation = resultat.getObject("dateReservation", LocalDate::class.java),
                        prix = resultat.getDouble("prix"),
                        status = Réservation.Status.valueOf(resultat.getString("status").uppercase())
                    )
                )
            }}
        return reservations
    }

    override fun chercherUneReservationParUtilisateur(idUtilisateur: Int, idReservation :Int ): Réservation? {
        return db.query("SELECT * FROM Reservation WHERE idUtilisateur = ? AND idReservation = ? LIMIT 1", arrayOf(idUtilisateur,idReservation)) { resultat, _ ->
            Réservation(
                id = resultat.getInt("id"),
                locataire = Utilisateur(
                    id = resultat.getInt("idUtilisateur"),
                    nom = resultat.getString("nom"),
                    prénom = resultat.getString("prénom"),
                    email = resultat.getString("email"),
                    motDePasse = resultat.getString("motDePasse"),
                    téléphone = resultat.getString("téléphone"),
                    role = Utilisateur.Role.valueOf(resultat.getString("role").uppercase()),
                    scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                    anneeNaissance = resultat.getInt("anneeNaissance"),
                    sexe = Utilisateur.Sexe.valueOf(resultat.getString("sexe").uppercase()),
                    dateCréation = resultat.getObject("dateCréation", LocalDate::class.java)
                ),
              /*  propriété = Propriété(
                    id = resultat.getInt("id"),
                    titre = resultat.getString("titre"),
                    description = resultat.getString("description"),
                    type = resultat.getString("type"),
                    adresse = resultat.getString("adresse"),
                    nbChambres = resultat.getInt("nbChambres"),
                    nbSallesDeBain = resultat.getInt("nbSallesDeBain"),
                    capacitéMax = resultat.getInt("capacitéMax"),
                    prixParNuit = resultat.getDouble("prixParNuit"),
                    photos = getPhotosByProprieteId(resultat.getInt("id")),
                    equipements = getEquipementsByProprieteId(resultat.getInt("id")),
                    datesDisponibles = getDatesDisponiblesByProprieteId(resultat.getInt("id")),
                    animauxAcceptes = resultat.getBoolean("animauxAcceptes"),
                    propriétaire = getUtilisateurById(resultat.getInt("proprietaireId")) ?: throw RuntimeException("P,ropriétaire not found") */
                propriété = Propriété(
                    id = 1,
                    titre = "exemple titre",
                    description = "exemple titre",
                    type = "Apartement",
                    adresse = "exemple",
                    nbChambres = 1,
                    nbSallesDeBain = 1,
                    capacitéMax = 2,
                    prixParNuit = 100.0,
                    photos = emptyList(),
                    equipements = listOf("WiFi"),
                    datesDisponibles = emptyList(),
                    animauxAcceptes = true,
                    propriétaire = Utilisateur(
                        id = 1,
                        nom = "exemple",
                        prénom = "exemple",
                        email = "exemple@exemple.com",
                        motDePasse = "exemple",
                        téléphone = "exemple",
                        role = Utilisateur.Role.PROPRIÉTAIRE,
                        scoreSatisfaction = 4.5,
                        anneeNaissance = 1980,
                        sexe = Utilisateur.Sexe.HOMME,
                        dateCréation = LocalDate.now())),
                dateArrivée = resultat.getObject("dateDebut", LocalDate::class.java),
                dateDépart = resultat.getObject("dateFin", LocalDate::class.java),
                dateRéservation = resultat.getObject("dateReservation", LocalDate::class.java),
                prix = resultat.getDouble("prix"),
                status = Réservation.Status.valueOf(resultat.getString("status").toUpperCase())
            )
        }.firstOrNull()
    }
}
