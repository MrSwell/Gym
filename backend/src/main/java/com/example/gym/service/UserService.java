package com.example.gym.service;

import com.example.gym.model.User;

import java.util.List;

public interface UserService {

    User create(User user);

    List<User> findAll();

    User findByDocumentNumber(Long documentNumber);

    User update(Long documentNumber, User user);

    void delete(Long documentNumber);
}
