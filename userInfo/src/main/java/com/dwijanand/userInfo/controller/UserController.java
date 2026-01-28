package com.dwijanand.userInfo.controller;


import com.dwijanand.userInfo.dto.UserDTO;
import com.dwijanand.userInfo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @PostMapping("/addUser")
  public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO userDTO) {
      UserDTO addUser= userService.addUser(userDTO);
    return new ResponseEntity<>(addUser, HttpStatus.CREATED);
  }

  @GetMapping("/fetchUserById/{userId}")
  public ResponseEntity<UserDTO> fetchUserDetailsById(@PathVariable Integer userId) {
        return userService.fetchUserDetailsById(userId);
  }

}
