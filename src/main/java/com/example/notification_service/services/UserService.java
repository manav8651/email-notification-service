package com.example.notification_service.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.notification_service.exceptions.ModelBadRequestException;
import com.example.notification_service.exceptions.ModelConflictException;
import com.example.notification_service.model.OutboxModel;
import com.example.notification_service.model.UserDto;
import com.example.notification_service.model.UserModel;
import com.example.notification_service.model.UserRequestDto;
import com.example.notification_service.repository.IOutboxRepository;
import com.example.notification_service.repository.IUserRepository;

@Service
public class UserService {

    private final IUserRepository userRepository;
    private final IOutboxRepository outboxRepository;

    public UserService(IUserRepository userRepository, IOutboxRepository outboxRepository) {
        this.userRepository = userRepository;
        this.outboxRepository = outboxRepository;
    }

    public UserDto saveUser(UserRequestDto user) {
        // validate request object.
        ValidateUser(user);
        
        UserModel newUser = new UserModel();

        // hash the password
        String hashedPassword = new BCryptPasswordEncoder().encode(user.getPassword());

        // creating mapped object of UserDto.
        newUser.setName(user.getName());
        newUser.setEmail(user.getEmail());
        newUser.setAddressLine1(user.getAddressLine1());
        newUser.setAddressLine2(user.getAddressLine2());
        newUser.setPassword(hashedPassword);

        userRepository.save(newUser);
        addOutboxEvent(newUser);

        return user;
    }

    public void addOutboxEvent(UserModel newUser) {
        OutboxModel outboxData = new OutboxModel();
        outboxData.setEventName("UserRegistered");

        // set the current date time
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        outboxData.setEventdate(formattedDateTime);
        outboxData.setState("NOTPROCESSED");
        outboxData.setEventData(newUser.getEmail());

        outboxRepository.save(outboxData);
    }

    public void ValidateUser(UserRequestDto user) {
        // some basic validation
        if(user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new ModelBadRequestException("Email Id is required");
        }
        if(user.getName() == null || user.getName().isEmpty()) {
            throw new ModelBadRequestException("Name is required");
        }

        UserModel existingUser = userRepository.findByEmail(user.getEmail());
        System.out.println("Is it async");
        if(existingUser != null) {
            throw new ModelConflictException("User Already exists with this email.");
        }
    }

}
