package crosemont.firebnb

import crosemont.firebnb.Modeles.Utilisateur
import java.sql.Blob
import java.time.LocalDate

data class Propriété(val id: Int,
                     val titre: String,
                     val description: String,
                     val type: String,
                     val adresse: String,
                     val nbChambres: Int,
                     val nbSallesDeBain: Int,
                     val capacitéMax: Int,
                     val prixParNuit: Double,
                     val photos: List<Blob>?,
                     val equipements: List<String> = emptyList(),
                     val datesDisponibles: List<LocalDate> = emptyList(),
                     val animauxAcceptes: Boolean,
                     val propriétaire: Utilisateur,
){
}