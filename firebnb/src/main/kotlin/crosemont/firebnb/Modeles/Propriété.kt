package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Utilisateur
import java.sql.Blob
import java.time.LocalDate
import com.fasterxml.jackson.annotation.JsonFormat

data class Propriété(val id: Int,
                     val titre: String,
                     val description: String,
                     val adresse: String,
                     val nbChambres: Int,
                     val nbSallesDeBain: Int,
                     val capacitéMax: Int,
                     val prixParNuit: Double,
                     val photos: List<String>?,
                     val equipements: List<String> = emptyList(),
                     @JsonFormat(pattern = "yyyy-MM-dd")
                     val datesDisponibles: List<DateDisponible>? = emptyList(),
                     val animauxAcceptes: Boolean,
                     val propriétaire: Utilisateur,
)



data class DateDisponible(
    @JsonFormat(pattern = "yyyy-MM-dd")
    val dateDebut: LocalDate,
    @JsonFormat(pattern = "yyyy-MM-dd")
    val dateFin: LocalDate
)









