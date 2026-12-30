package com.teach.todolist.service;

import com.teach.todolist.dto.req.LoginReqDTO;
import com.teach.todolist.dto.req.UserReqDTO;
import com.teach.todolist.dto.res.LoginResDTO;
import com.teach.todolist.dto.res.UserResDTO;
import com.teach.todolist.exception.InvalidCredentialsException;
import com.teach.todolist.exception.UserNotFoundException;
import com.teach.todolist.exception.UsernameAlreadyExistsException;
import com.teach.todolist.model.User;
import com.teach.todolist.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public UserResDTO createUser(UserReqDTO dto) {

        validate(dto.username(), dto.password());

        if (userRepository.existsByUsername(dto.username())){
            throw new UsernameAlreadyExistsException("username already exists");
        }

        User user = new User();

        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password()));

        userRepository.save(user);

        return new UserResDTO(user.getId(), user.getUsername());
    }

    public LoginResDTO login(LoginReqDTO dto) {
        validate(dto.username(), dto.password());
        Optional<User> optionalUser = userRepository.findByUsername(dto.username());

        if (optionalUser.isEmpty()){
            throw new UserNotFoundException("user not found");
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(
                dto.password(),
                user.getPassword()
        )){
            throw new InvalidCredentialsException("Invalid password");
        }

        return new LoginResDTO("Login Successful");
    }

    private void validate(String username, String password) {
        if (username == null) {
            throw new IllegalArgumentException("username cannot be null");
        }

        if (password == null) {
            throw new IllegalArgumentException("password cannot be null");
        }

        if (username.isEmpty()) {
            throw new IllegalArgumentException("username cannot be empty");
        }

        if (password.isEmpty()) {
            throw new IllegalArgumentException("password cannot be empty");
        }
    }

}
