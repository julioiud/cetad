package co.mil.fac.cetad.app.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;

@Entity
@Table(name = "usuarios")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Setter
@Getter
public class UserEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(length = 50, nullable = false, unique = true)
    String username;

    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    String password;

    @Column(nullable = false)
    Boolean enabled = true;

    public void setEncodedPassword(String encodedPassword) {
        this.password = encodedPassword;
    }
}

