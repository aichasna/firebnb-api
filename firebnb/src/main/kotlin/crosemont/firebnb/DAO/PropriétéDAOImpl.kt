package crosemont.firebnb.DAO
import crosemont.firebnb.DateDisponible
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.context.annotation.Primary
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.stereotype.Repository
import java.sql.ResultSet
import java.time.LocalDate
import java.sql.PreparedStatement
import java.time.Instant
import java.sql.Date
import java.time.ZoneId

@Repository
@Primary
class PropriétéDAOImpl(private val db: JdbcTemplate) : PropriétéDAO{

    private val propriétéMapper = RowMapper<Propriété> { resultat: ResultSet, _ ->
        Propriété(
            id = resultat.getInt("id"),
            titre = resultat.getString("titre"),
            description = resultat.getString("description"),
            adresse = resultat.getString("adresse"),
            nbChambres = resultat.getInt("nbChambres"),
            nbSallesDeBain = resultat.getInt("nbSallesDeBain"),
            capacitéMax = resultat.getInt("capaciteMax"),
            prixParNuit = resultat.getDouble("prixParNuit"),
            animauxAcceptes = resultat.getBoolean("animauxAcceptes"),
            propriétaire = Utilisateur(
                id = resultat.getInt("utilisateurId"),
                nom = resultat.getString("nom"),
                prénom = resultat.getString("prenom"),
                email = resultat.getString("email"),
                motDePasse = resultat.getString("motDePasse"),
                téléphone = resultat.getString("telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("role")),
                scoreSatisfaction = resultat.getDouble("scoreSatisfaction"),
                anneeNaissance = resultat.getInt("anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = resultat.getString("sexe").let { Utilisateur.Sexe.valueOf(it) },
                dateCréation = resultat.getObject("dateCreation", LocalDate::class.java)
            ),
            photos = emptyList(),
            equipements = emptyList(),
            datesDisponibles = emptyList()
        )
    }
    
    override fun chercherTous(): List<Propriété> {
        val propertiesQuery = """
            SELECT * 
            FROM Propriete
            JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id
        """
        
        val properties = db.query(propertiesQuery, propriétéMapper)
        
        properties.forEach { property ->

            val photosQuery = "SELECT photo FROM photos WHERE proprieteId = ?"
            val photos = db.query(
                photosQuery,
                { rs, _ -> rs.getString("photo") },
                property.id
            )
            property.photos = photos
            
            val datesQuery = """
                SELECT dateDebut, dateFin 
                FROM datesDisponibles 
                WHERE proprieteId = ?
            """
            val dates = db.query(
                datesQuery,
                { rs, _ ->
                    val dateDebut = Instant.ofEpochMilli(rs.getLong("dateDebut"))
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
                    val dateFin = Instant.ofEpochMilli(rs.getLong("dateFin"))
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
            
                    DateDisponible(dateDebut, dateFin)
                },
                property.id
            )
            property.datesDisponibles = dates
        }
        
        return properties
    }

    override fun chercherParId(id: Int): Propriété? {
        val propertyQuery = """
            SELECT * 
            FROM Propriete
            JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id
            WHERE Propriete.id = ?
        """
    
        val property = db.query(propertyQuery, propriétéMapper, id).firstOrNull()
    
        property?.let {
            val photosQuery = "SELECT photo FROM photos WHERE proprieteId = ?"
            val photos = db.query(
                photosQuery,
                { rs, _ -> rs.getString("photo") },
                id
            )
            it.photos = photos

        val datesQuery = """
        SELECT dateDebut, dateFin 
        FROM datesDisponibles 
        WHERE proprieteId = ?
        """
        val dates = db.query(
        datesQuery,
        { rs, _ ->
            val dateDebut = Instant.ofEpochMilli(rs.getLong("dateDebut"))
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            val dateFin = Instant.ofEpochMilli(rs.getLong("dateFin"))
                .atZone(ZoneId.systemDefault())
                .toLocalDate()

            DateDisponible(dateDebut, dateFin)
        },
        property.id
        )
        property.datesDisponibles = dates
     }

        return property
 }

    override fun chercherParType(type: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE type = ?",
            propriétéMapper,
            type
        )
    }

    override fun chercherDisponibilitésParPropriété(dateDebutRecherche: LocalDate, dateFinRecherche: LocalDate): List<Propriété> {
        return db.query(
        """
        SELECT * 
        FROM Propriete
        JOIN datesDisponibles ON Propriete.id = datesDisponibles.proprieteId
        JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id
        WHERE dateDebut <= ? AND (dateFin IS NULL OR dateFin >= ?)
        """.trimIndent(),
        propriétéMapper,
        dateFinRecherche,  
        dateDebutRecherche 
    )

    }

    override fun chercherParAdresse(adresseRecherche: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id WHERE adresse LIKE ?",
            arrayOf("%$adresseRecherche%"),
            propriétéMapper
        )
    }

    override fun chercherParPrix(prixParNuit: Double): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id WHERE prixParNuit <= ?",
            propriétéMapper,
            prixParNuit
        )
    }

    override fun chercherParEquipements(equipements: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN equipements ON equipements.proprieteId = Propriete.id JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE equipements.nom LIKE ?",
            propriétéMapper,
            "%$equipements%"
        )
    }

    override fun obtenirPhotosPropriété(id: Int): List<ByteArray> {
        val query = "SELECT photo FROM photos JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id WHERE proprieteId = ?"
        return db.query(query, { rs, _ -> rs.getBytes("photo") }, id)
    }

    override fun ajouter(propriete: Propriété): Propriété? {
        val sql = """
            INSERT INTO Propriete (
                titre, description, adresse, nbChambres, nbSallesDeBain, capaciteMax, 
                prixParNuit, animauxAcceptes, utilisateurId
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """

        db.update { connection: java.sql.Connection ->
            val ps: PreparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
            ps.setString(1, propriete.titre)
            ps.setString(2, propriete.description)
            ps.setString(3, propriete.adresse)
            ps.setInt(4, propriete.nbChambres)
            ps.setInt(5, propriete.nbSallesDeBain ?: 0) 
            ps.setInt(6, propriete.capacitéMax)
            ps.setDouble(7, propriete.prixParNuit)
            ps.setBoolean(8, propriete.animauxAcceptes)
            ps.setInt(9, propriete.propriétaire.id)
            ps
        }

        val proprieteId = db.queryForObject("SELECT LAST_INSERT_ID()", Int::class.java) ?: throw RuntimeException("Échec de la récupération de l'ID")

        propriete.equipements?.forEach { equipement ->
            val sqlEquipement = "INSERT INTO equipements (nom, proprieteId) VALUES (?, ?)"
            db.update(sqlEquipement, equipement, proprieteId)
        }

        propriete.photos?.forEach { photo ->
            val sqlPhoto = "INSERT INTO photos (photo, proprieteId) VALUES (?, ?)"
            db.update(sqlPhoto, photo, proprieteId)
        }

        propriete.datesDisponibles?.forEach { dateDisponible ->
            val sqlDate = "INSERT INTO datesDisponibles (dateDebut, dateFin, proprieteId) VALUES (?, ?, ?)"
            db.update(
                sqlDate,
                java.sql.Date.valueOf(dateDisponible.dateDebut),
                java.sql.Date.valueOf(dateDisponible.dateFin),
                proprieteId
            )
        }

        return propriete.copy(id = proprieteId)    
    }
    
    

    override fun modifier(id: Int, propriete: Propriété): Propriété? {
        val nbLignesAffectées = db.update(
            """
            UPDATE Propriete SET 
                titre = ?, 
                description = ?, 
                adresse = ?, 
                nbChambres = ?, 
                nbSallesDeBain = ?, 
                capaciteMax = ?, 
                prixParNuit = ?, 
                animauxAcceptes = ?, 
                utilisateurId = ?
            WHERE id = ?
            """,
            propriete.titre,
            propriete.description,
            propriete.adresse,
            propriete.nbChambres,
            propriete.nbSallesDeBain,
            propriete.capacitéMax,
            propriete.prixParNuit,
            propriete.animauxAcceptes,
            propriete.propriétaire.id,
            id
        )

        println("Rows affected: $nbLignesAffectées")
    
        if (nbLignesAffectées <= 0) {
            return null 
        }
    
        db.update("DELETE FROM equipements WHERE proprieteId = ?", id)
        db.update("DELETE FROM photos WHERE proprieteId = ?", id)
        db.update("DELETE FROM datesDisponibles WHERE proprieteId = ?", id)
    
        propriete.equipements?.forEach { equipement ->
            val sqlEquipement = "INSERT INTO equipements (nom, proprieteId) VALUES (?, ?)"
            db.update(sqlEquipement, equipement, id)
        }
    
        propriete.photos?.forEach { photo ->
            val sqlPhoto = "INSERT INTO photos (photo, proprieteId) VALUES (?, ?)"
            db.update(sqlPhoto, photo, id)
        }
    
        propriete.datesDisponibles?.forEach { dateDisponible ->
            val sqlDate = "INSERT INTO datesDisponibles (dateDebut, dateFin, proprieteId) VALUES (?, ?, ?)"
            db.update(
                sqlDate,
                java.sql.Date.valueOf(dateDisponible.dateDebut),
                java.sql.Date.valueOf(dateDisponible.dateFin),
                id
            )
        }
    
        return propriete.copy(id = id)
    }
    

    override fun effacer(id: Int) {
        db.update("DELETE FROM equipements WHERE proprieteId = ?", id)
        db.update("DELETE FROM photos WHERE proprieteId = ?", id)
        db.update("DELETE FROM datesDisponibles WHERE proprieteId = ?", id)
        db.update("DELETE FROM Propriete WHERE id = ?", id)
    }

}