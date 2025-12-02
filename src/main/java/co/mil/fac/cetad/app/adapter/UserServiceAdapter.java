package co.mil.fac.cetad.app.adapter;

import co.mil.fac.cetad.app.domain.model.User;
import co.mil.fac.cetad.app.port.UserPort;
import co.mil.fac.cetad.app.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Adaptador que implementa UserPort
 * Conecta los controllers con los servicios de negocio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Component
@AllArgsConstructor
public class UserServiceAdapter implements UserPort {

    private final UserService userService;

    @Override
    public String register(User user) {
        return userService.register(user);
    }

    @Override
    public String login(String username, String password) {
        return userService.login(username, password);
    }
}

