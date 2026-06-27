package com.example.HTStore.dto;

import lombok.Data;

@Data
public class UserRequest {

    private String fullName;

    private String email;

    private String password;

    private String phone;

    private String address;

    private String avatar;

    private long role_id;
}
