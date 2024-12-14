package crosemont.firebnb.Controleurs.Exceptions


import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

class OpérationNonAutoriséeException(message: String? = null, cause: Throwable? = null) : RuntimeException(message, cause) {
}
