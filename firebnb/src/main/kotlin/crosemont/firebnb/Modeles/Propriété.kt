package crosemont.firebnb

import crosemont.firebnb.Modeles.Utilisateur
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
                     val photo: ByteArray?,
                     val equipements: List<String> = mutableListOf(),
                     val datesDisponibles: List<LocalDate> = mutableListOf(),
                     val animauxAcceptes: Boolean,
                     val disponible: Boolean,
                     val propriétaire: Utilisateur,
){
}