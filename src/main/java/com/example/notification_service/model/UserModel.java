package com.example.notification_service.model;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Document("UserModel")
public class UserModel {
    private String name;
    private String email;
    private String password;
    private String addressLine1;
    private String addressLine2;
}
