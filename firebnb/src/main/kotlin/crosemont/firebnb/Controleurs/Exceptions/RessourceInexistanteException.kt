package crosemont.firebnb.Controleurs.Exceptions



import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.server.ResponseStatusException

class RessourceInexistanteException(message: String? = null, cause: Throwable? = null) : ResponseStatusException(HttpStatus.NOT_FOUND, message, cause) {
}
