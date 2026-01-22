package com.salonapp.dto;

import com.salonapp.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String phone;
    private Role role;

}
