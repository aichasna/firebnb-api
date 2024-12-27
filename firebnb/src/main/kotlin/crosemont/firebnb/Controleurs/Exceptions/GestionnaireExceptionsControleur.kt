package crosemont.firebnb.Controleurs.Exceptions

import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.context.request.WebRequest
import org.springframework.http.HttpStatus
import java.time.LocalDateTime
import crosemont.firebnb.Controleurs.Exceptions.RessourceInexistanteException
import crosemont.firebnb.Controleurs.Exceptions.RequeteMalFormuleException
import crosemont.firebnb.Controleurs.Exceptions.ConflitAvecUneRessourceExistanteException
import crosemont.firebnb.Controleurs.Exceptions.OpérationNonAutoriséeException
import crosemont.firebnb.Controleurs.Exceptions.JetonNonValideException
import MessageErreur

@RestControllerAdvice
class GestionnaireExceptionsControleur() {

    @ExceptionHandler(RessourceInexistanteException::class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    fun gérerRessourceInexistanteException(exception: RessourceInexistanteException, requête: WebRequest): MessageErreur =
        MessageErreur(HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), exception.message, requête.getDescription(false))

    @ExceptionHandler(RequeteMalFormuleException::class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    fun gérerRequêteMalFormuléeException(exception: RequeteMalFormuleException, requête: WebRequest): MessageErreur =
            MessageErreur(HttpStatus.BAD_REQUEST.value(), LocalDateTime.now(), exception.message, requête.getDescription(false))

    @ExceptionHandler(ConflitAvecUneRessourceExistanteException::class)
    @ResponseStatus(code = HttpStatus.CONFLICT)
    fun gérerConflitAvecUneRessourceExistanteException(exception: ConflitAvecUneRessourceExistanteException, requête: WebRequest): MessageErreur =
                MessageErreur(HttpStatus.CONFLICT.value(), LocalDateTime.now(), exception.message, requête.getDescription(false))

    @ExceptionHandler(OpérationNonAutoriséeException::class)
    @ResponseStatus(code = HttpStatus.FORBIDDEN)
    fun OpérationNonAutoriséeException(exception: OpérationNonAutoriséeException, requête: WebRequest): MessageErreur =
                MessageErreur(HttpStatus.FORBIDDEN.value(), LocalDateTime.now(), exception.message, requête.getDescription(false))

    @ExceptionHandler(JetonNonValideException::class)
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    fun OpérationNonAutoriséeException(exception: JetonNonValideException, requête: WebRequest): MessageErreur =
                MessageErreur(HttpStatus.UNAUTHORIZED.value(), LocalDateTime.now(), exception.message, requête.getDescription(false))

}
