package co.mil.fac.cetad.app.port;

/**
 * Puerto de salida para autenticación
 * Define la operación sin depender de infraestructura
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface AuthenticationService {

    void authenticate(String username, String password);
}

