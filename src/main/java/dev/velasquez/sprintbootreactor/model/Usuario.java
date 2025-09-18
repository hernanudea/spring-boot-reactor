package dev.velasquez.sprintbootreactor.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Usuario {
    private String name;
    private String lastName;
    private String password;

    @Override
    public String toString() {
        return "Usuario{" +
               "name='" + name + '\'' +
               ", lastName='" + lastName + '\'' +
               ", password='" + password + '\'' +
               '}';
    }
}
