package crosemont.firebnb.DAO
import crosemont.firebnb.DateDisponible
import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import crosemont.firebnb.DateDisponible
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
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource

@Repository
@Primary
class PropriétéDAOImpl(private val db: JdbcTemplate) : PropriétéDAO {

    private val namedDb = NamedParameterJdbcTemplate(db)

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
        val propriétés = db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id",
            propriétéMapper
        )

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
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
        val propriétés = db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE type = ?",
            propriétéMapper,
            type
        )

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
    }

    override fun chercherDisponibilitésParPropriété(dateDebutRecherche: LocalDate, dateFinRecherche: LocalDate): List<Propriété> {
        val propriétés = db.query(
            """
            SELECT DISTINCT Propriete.*, Utilisateur.*
            FROM Propriete
            JOIN datesDisponibles ON Propriete.id = datesDisponibles.proprieteId
            JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id
            WHERE dateDebut <= ? AND (dateFin IS NULL OR dateFin >= ?)
            """.trimIndent(),
            propriétéMapper,
            dateFinRecherche,
            dateDebutRecherche
        )

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
    }

    override fun chercherParAdresse(adresseRecherche: String): List<Propriété> {
        val propriétés = db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE adresse LIKE ?",
            propriétéMapper,
            "%$adresseRecherche%"
        )

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
    }

    override fun chercherParPrix(prixParNuit: Double): List<Propriété> {
        val propriétés = db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE prixParNuit <= ?",
            propriétéMapper,
            prixParNuit
        )

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
    }

    override fun chercherParEquipements(equipements: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN equipements ON equipements.proprieteId = Propriete.id JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id WHERE equipements.nom LIKE ?",
            propriétéMapper,
            "%$equipements%"
        )
    }

    override fun obtenirPhotosPropriété(id: Int): List<String> {
        val query = "SELECT photo FROM photos WHERE proprieteId = ?"
        return db.query(query, { rs, _ -> rs.getString("photo") }, id)
    }

    override fun chercherParCritères(
        capacitéMax: Int?,
        prixParNuit: Double?,
        adresse: String?,
        dateDebut: LocalDate?,
        dateFin: LocalDate?
    ): List<Propriété> {
        val sql = StringBuilder(
            """
            SELECT DISTINCT Propriete.*, Utilisateur.*
            FROM Propriete
            JOIN Utilisateur ON Propriete.utilisateurId = Utilisateur.id
            LEFT JOIN datesDisponibles ON Propriete.id = datesDisponibles.proprieteId
            WHERE 1=1
            """
        )
        val paramètres = mutableListOf<Any>()

        capacitéMax?.let {
            sql.append(" AND capaciteMax >= ?")
            paramètres.add(it)
        }

        prixParNuit?.let {
            sql.append(" AND prixParNuit <= ?")
            paramètres.add(it)
        }

        adresse?.let {
            sql.append(" AND adresse LIKE ?")
            paramètres.add("%$it%")
        }

        if (dateDebut != null && dateFin != null) {
            sql.append(" AND (datesDisponibles.dateDebut <= ? AND (datesDisponibles.dateFin >= ? OR datesDisponibles.dateFin IS NULL))")
            paramètres.add(dateFin)
            paramètres.add(dateDebut)
        }

        val propriétés = db.query(sql.toString(), propriétéMapper, *paramètres.toTypedArray())

        assignerDonnéesLiéesAuxPropriétés(propriétés)

        return propriétés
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

        val proprieteId = db.queryForObject("SELECT LAST_INSERT_ID()", Int::class.java)
            ?: throw RuntimeException("Échec de la récupération de l'ID")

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

    private fun assignerDonnéesLiéesAuxPropriétés(propriétés: List<Propriété>) {
        val ids = propriétés.map { it.id }
        if (ids.isEmpty()) {
            return
        }

        val params = MapSqlParameterSource("ids", ids)

        val equipementsMap = namedDb.query(
            "SELECT proprieteId, nom FROM equipements WHERE proprieteId IN (:ids)",
            params,
            RowMapper { rs, _ -> Pair(rs.getInt("proprieteId"), rs.getString("nom")) }
        ).groupBy({ pair -> pair.first }, { pair -> pair.second })

        val photosMap = namedDb.query(
            "SELECT proprieteId, photo FROM photos WHERE proprieteId IN (:ids)",
            params,
            RowMapper { rs, _ -> Pair(rs.getInt("proprieteId"), rs.getString("photo")) }
        ).groupBy({ pair -> pair.first }, { pair -> pair.second })

        val datesDisponiblesMap = namedDb.query(
            "SELECT proprieteId, dateDebut, dateFin FROM datesDisponibles WHERE proprieteId IN (:ids)",
            params,
            RowMapper { rs, _ ->
                Pair(
                    rs.getInt("proprieteId"),
                    DateDisponible(
                        dateDebut = rs.getDate("dateDebut").toLocalDate(),
                        dateFin = rs.getDate("dateFin").toLocalDate()
                    )
                )
            }
        ).groupBy({ pair -> pair.first }, { pair -> pair.second })

        propriétés.forEach { propriété ->
            propriété.equipements = equipementsMap[propriété.id] ?: emptyList()
            propriété.photos = photosMap[propriété.id] ?: emptyList()
            propriété.datesDisponibles = datesDisponiblesMap[propriété.id] ?: emptyList()
        }
    }
}
