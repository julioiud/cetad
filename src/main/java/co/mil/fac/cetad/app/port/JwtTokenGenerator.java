package co.mil.fac.cetad.app.port;

/**
 * Puerto de salida para generación de tokens JWT
 * Define la operación sin depender de infraestructura
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface JwtTokenGenerator {

    String generateToken(String username);
}

