package crosemont.firebnb.Controleurs.Exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.server.ResponseStatusException

class ConflitAvecUneRessourceExistanteException(message: String? = null, cause: Throwable? = null) : ResponseStatusException(HttpStatus.CONFLICT, message, cause) {

}