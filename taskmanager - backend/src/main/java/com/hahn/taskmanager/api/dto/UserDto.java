package com.hahn.taskmanager.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserDto {

    private String id;

    @Email
    @NotBlank
    private String email;

    public UserDto() {}

    // ✅ constructeur utilisé par UserMapper
    public UserDto(String id, String email) {
        this.id = id;
        this.email = email;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
