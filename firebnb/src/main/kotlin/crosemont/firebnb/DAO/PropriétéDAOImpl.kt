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
        return db.query("SELECT * FROM Propriétés JOIN Utilisateurs ON Propriétés.propriétaire_id = Utilisateurs.id", propriétéMapper)
    }

    override fun chercherParId(id: Int): Propriété? {
        return db.query(
            "SELECT * FROM Propriétés JOIN Utilisateurs ON Propriétés.propriétaire_id = Utilisateurs.id WHERE Propriétés.id = ?",
            propriétéMapper,
            id
        ).firstOrNull()    }

    override fun ajouter(element: Propriété): Propriété? {
        val nbLignesAffectées  = db.update(
            """
            INSERT INTO Propriétés (titre, description, type, adresse, nb_chambres, nb_salles_de_bain, capacité_max, prix_par_nuit, animaux_acceptes, propriétaire_id)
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
            UPDATE Propriétés SET titre = ?, description = ?, type = ?, adresse = ?, 
            nb_chambres = ?, nb_salles_de_bain = ?, capacité_max = ?, prix_par_nuit = ?, animaux_acceptes = ?, propriétaire_id = ?
            WHERE id = ?
            """,
            element.titre, element.description, element.type, element.adresse, element.nbChambres, element.nbSallesDeBain,
            element.capacitéMax, element.prixParNuit, element.animauxAcceptes, element.propriétaire.id, id
        )
        return if (nbLignesAffectées > 0) element else null
    }

    override fun effacer(id: Int) {
        db.update("DELETE FROM Propriétés WHERE id = ?", id)
    }

    override fun chercherParType(type: String): List<Propriété> {
        return db.query(
            "SELECT * FROM Propriétés JOIN Utilisateurs ON Propriétés.propriétaire_id = Utilisateurs.id WHERE type = ?",
            propriétéMapper,
            type
        )
    }

    override fun chercherDisponibilitésParPropriété(idPropriété: Int): List<LocalDate> {
        return db.query(
            "SELECT date_disponible FROM Disponibilités WHERE id_propriété = ?",
            { rs, _ -> rs.getObject("date_disponible", LocalDate::class.java) },
            idPropriété
        )
    }

    override fun chercherParAdresse(adresseRecherche: String): List<Propriété> {
        val sql = "SELECT * FROM Propriétés WHERE adresse LIKE ?"
        return db.query(sql, arrayOf("%$adresseRecherche%"), propriétéMapper)
    }

    override fun obtenirÉquipements(idPropriété: Int): List<String> {
        return db.query(
            "SELECT nom FROM Équipements WHERE id_propriété = ?",
            { rs, _ -> rs.getString("nom") },
            idPropriété
        )
    }

}