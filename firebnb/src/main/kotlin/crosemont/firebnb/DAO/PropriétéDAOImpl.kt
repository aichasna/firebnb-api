package crosemont.firebnb.DAO

import crosemont.firebnb.Modeles.Utilisateur
import crosemont.firebnb.Propriété
import org.springframework.context.annotation.Primary
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.stereotype.Repository
import java.sql.ResultSet
import java.time.LocalDate

@Repository
@Primary
class PropriétéDAOImpl(private val db: JdbcTemplate) : PropriétéDAO{

    private val propriétéMapper = RowMapper<Propriété> { resultat: ResultSet, _ ->
        Propriété(
            id = resultat.getInt("id"),
            titre = resultat.getString("titre"),
            description = resultat.getString("description"),
            type = resultat.getString("type"),
            adresse = resultat.getString("adresse"),
            nbChambres = resultat.getInt("nb_chambres"),
            nbSallesDeBain = resultat.getInt("nb_salles_de_bain"),
            capacitéMax = resultat.getInt("capacite_max"),
            prixParNuit = resultat.getDouble("prix_par_nuit"),
            animauxAcceptes = resultat.getBoolean("animaux_acceptes"),
            propriétaire = Utilisateur(
                id = resultat.getInt("propriétaire_id"),
                nom = resultat.getString("propriétaire_nom"),
                prénom = resultat.getString("propriétaire_prenom"),
                email = resultat.getString("propriétaire_email"),
                motDePasse = resultat.getString("propriétaire_motDePasse"),
                téléphone = resultat.getString("propriétaire_telephone"),
                role = Utilisateur.Role.valueOf(resultat.getString("propriétaire_role")),
                scoreSatisfaction = resultat.getDouble("propriétaire_scoreSatisfaction"),
                anneNaissance = resultat.getInt("propriétaire_anneeNaissance").takeIf { !resultat.wasNull() },
                sexe = Utilisateur.Sexe.valueOf(resultat.getString("propriétaire_sexe")),
                dateCréation = resultat.getObject("propriétaire_dateCreation", LocalDate::class.java)
            ),
            photos = emptyList(),
            equipements = emptyList(),
            datesDisponibles = emptyList()
        )
    }

    override fun chercherTous(): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id",
            propriétéMapper
        )
    }

    override fun chercherParId(id: Int): Propriété? {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id WHERE Propriete.id = ?",
            propriétéMapper,
            id
        ).firstOrNull()    }

    override fun chercherParType(type: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete JOIN Utilisateur ON Propriete.utilisateurId  = Utilisateur.id WHERE type = ?",
            propriétéMapper,
            type
        )
    }

    override fun chercherDisponibilitésParPropriété(idPropriété: Int): List<LocalDate> {
        return db.query(
            "SELECT dateDebut FROM datesDisponibles WHERE proprieteId = ?",
            { rs, _ -> rs.getObject("dateDebut", LocalDate::class.java) },  // Use dateDebut instead of date_disponible
            idPropriété
        )
    }

    override fun chercherParAdresse(adresseRecherche: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete WHERE adresse LIKE ?",
            arrayOf("%$adresseRecherche%"),
            propriétéMapper
        )
    }

    override fun chercherParPrix(prixParNuit: Double): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriete WHERE prixParNuit <= ?",
            propriétéMapper,
            prixParNuit
        )
    }

    override fun chercherParEquipements(equipements: String): List<Propriété> {
        return db.query(
            "SELECT * FROM equipements WHERE nom LIKE ?",
            propriétéMapper,
            "%$equipements%"
        )
    }

    override fun obtenirPhotosPropriété(id: Int): List<ByteArray> {
        val query = "SELECT photo FROM photos WHERE proprieteId = ?"
        return db.query(query, { rs, _ -> rs.getBytes("photo") }, id)
    }

    override fun ajouter(element: Propriété): Propriété? {
        val nbLignesAffectées  = db.update(
            """
            INSERT INTO Propriétés (titre, description, type, adresse, nbChambres, nbSallesDeBain, capaciteMax, prixParNuit, animauxAcceptes, utilisateurId)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """,
            element.titre, element.description, element.type, element.adresse,
            element.nbChambres, element.nbSallesDeBain, element.capacitéMax,
            element.prixParNuit, element.animauxAcceptes, element.propriétaire.id
        )
        return if (nbLignesAffectées > 0) element else null
    }

    override fun modifier(id: Int, element: Propriété): Propriété? {
        val nbLignesAffectées = db.update(
            """
            UPDATE Propriete SET titre = ?, description = ?, type = ?, adresse = ?, 
            nbChambres = ?, nbSallesDeBain = ?, capaciteMax = ?, prixParNuit = ?, animauxAcceptes = ?, utilisateurId  = ?
            WHERE id = ?
            """,
            element.titre, element.description, element.type, element.adresse, element.nbChambres, element.nbSallesDeBain,
            element.capacitéMax, element.prixParNuit, element.animauxAcceptes, element.propriétaire.id, id
        )
        return if (nbLignesAffectées > 0) element else null
    }

    override fun effacer(id: Int) {
        db.update("DELETE FROM Propriete WHERE id = ?", id)
    }

}