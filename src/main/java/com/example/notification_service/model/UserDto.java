package com.example.notification_service.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class UserDto {
    public String name;
    public String email;
    public String addressLine1;
    public String addressLine2;

    public UserDto() {} 
}
