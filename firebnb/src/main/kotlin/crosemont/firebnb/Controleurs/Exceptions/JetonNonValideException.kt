package crosemont.firebnb.Controleurs.Exceptions


import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class JetonNonValideException(message: String? = null, cause: Throwable? = null) : RuntimeException(message, cause) {
}
