package com.example.GestionProjet.service.impl;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.GestionProjet.entity.User;
import com.example.GestionProjet.model.LoginData;
import com.example.GestionProjet.repository.UserRepository;
import com.example.GestionProjet.security.service.JwtUtils;
import com.example.GestionProjet.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    @Override
    // cette methode sert a creer un utilisateur(employé ou admin)
    public User create(User user) {

        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new UnsupportedOperationException("ce username existe  déja");
        }
        // encodage de mot de passe
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public String login(LoginData login) {

        Authentication authenticate = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));

        if (authenticate.isAuthenticated()) {
            User user = userRepository.findByUsername(login.getUsername());
            return jwtUtils.generateToken(user);
        } else {
            return "connexion échoué";
        }

    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

}
