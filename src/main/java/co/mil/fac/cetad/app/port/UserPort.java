package co.mil.fac.cetad.app.port;

import co.mil.fac.cetad.app.domain.model.User;

/**
 * Puerto para operaciones con usuarios y autenticación
 * Representa la interfaz para llamar a los servicios de usuarios
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface UserPort {

    String register(User user);

    String login(String username, String password);
}

