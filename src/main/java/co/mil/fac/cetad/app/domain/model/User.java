package co.mil.fac.cetad.app.domain.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Setter
@Getter
public class User implements Serializable {

    Long id;
    String username;
    String password;
    Boolean enabled = true;

    public User() {
    }

    public User(Long id, String username, String password, Boolean enabled) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.enabled = enabled;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

