package co.mil.fac.cetad.app.port;

/**
 * Puerto de salida para codificación de contraseñas
 * Define la operación sin depender de infraestructura
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface PasswordEncoder {

    String encode(CharSequence rawPassword);
}

