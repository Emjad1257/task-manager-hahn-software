package com.hahn.taskmanager.domain.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {

    @Id
    private String id;   // MongoDB ID (ObjectId en String)

    @NotBlank
    private String email;

    @NotBlank
    @JsonIgnore
    private String password;

    // 🔴 PAS de @OneToMany en MongoDB
    // Les projets seront liés via userId dans Project

    public User() {}

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters / Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
