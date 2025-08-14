package org.example.usermanagement.Controller;

import org.example.usermanagement.Model.LoginUserRequest;
import org.example.usermanagement.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UsersController {

    private UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody LoginUserRequest loginUserRequest) {
        Map<String,String> response = userService.login(loginUserRequest.getUsername(), loginUserRequest.getPassword());
        return  ResponseEntity.ok(response);
    }
}
