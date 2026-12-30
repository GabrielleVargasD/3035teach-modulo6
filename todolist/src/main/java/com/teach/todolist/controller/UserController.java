package com.teach.todolist.controller;

import com.teach.todolist.dto.req.LoginReqDTO;
import com.teach.todolist.dto.req.UserReqDTO;
import com.teach.todolist.dto.res.LoginResDTO;
import com.teach.todolist.dto.res.UserResDTO;
import com.teach.todolist.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResDTO createUser(
            @RequestBody UserReqDTO dto
    ){
        UserResDTO response = userService.createUser(dto);

        return response;
    }

    @PostMapping("/login")
    public LoginResDTO login (
            @RequestBody LoginReqDTO dto
    ) {
        LoginResDTO response = userService.login(dto);
        return response;
    }

}
