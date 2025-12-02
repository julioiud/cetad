package co.mil.fac.cetad.app.domain.exception;

public class InternalServerErrorException extends DomainException {

    public InternalServerErrorException(String message) {
        super(message);
    }

    public InternalServerErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}

