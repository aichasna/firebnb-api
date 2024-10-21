package crosemont.firebnb.Modeles

import crosemont.firebnb.Modeles.Utilisateur
import java.time.LocalDate

data class Propriété(val id: Int,
                     val utilisateur: Utilisateur,
                     val adresse: String,
                     val photo: ByteArray?,
                     val equipements: List<String> = mutableListOf(),
                     val description: String,
                     val datesDisponibles: List<LocalDate> = mutableListOf(),
                     val nbChambres: Int,
                     val nbSallesDeBain: Int,
                     val animauxAcceptes: Boolean){
}