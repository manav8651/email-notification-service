package com.example.notification_service.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto extends UserDto {
    public String password;
    public UserRequestDto() {
        super();
    }
}
