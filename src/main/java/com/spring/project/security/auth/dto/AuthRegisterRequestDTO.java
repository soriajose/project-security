package com.spring.project.security.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRegisterRequestDTO {

    private String username;
    private String password;
    private String firstName;
    private String lastName;

}
