package com.example.notification_service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.notification_service.model.UserModel;

@Repository
public interface IUserRepository extends MongoRepository<UserModel, String>  {
    UserModel findByEmail(String email);
}
