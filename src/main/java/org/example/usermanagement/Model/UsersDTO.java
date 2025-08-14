package org.example.usermanagement.Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersDTO {
    private String id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;


    public UsersDTO() {
        // Default constructor
    }

    public UsersDTO(String id, String username, String firstName, String lastName, String email) {
        this.id = id;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;

    }
}
