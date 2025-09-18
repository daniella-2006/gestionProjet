package com.example.GestionProjet.service;

import java.util.List;

import com.example.GestionProjet.entity.User;
import com.example.GestionProjet.model.LoginData;

public interface UserService {

    public User create(User user);

    public String login(LoginData login);

    public List<User> getAllUsers();

}
