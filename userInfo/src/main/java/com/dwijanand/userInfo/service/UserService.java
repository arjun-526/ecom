package com.dwijanand.userInfo.service;

import com.dwijanand.userInfo.dto.UserDTO;
import com.dwijanand.userInfo.entity.User;
import com.dwijanand.userInfo.mapper.UserMapper;
import com.dwijanand.userInfo.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

   private final UserRepo userRepo;

    public UserDTO addUser(UserDTO userDTO) {
         User user = userRepo.save(UserMapper.INSTANCE.mapUserDTOtoUser(userDTO));
         return UserMapper.INSTANCE.mapUsertoUserDTO(user);
    }

    public ResponseEntity<UserDTO> fetchUserDetailsById(Integer userId) {
        Optional<User> fetchedUser = userRepo.findById(userId);

        if(fetchedUser.isPresent())
            return new ResponseEntity<>(UserMapper.INSTANCE.mapUsertoUserDTO(fetchedUser.get()), HttpStatus.OK);
          return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
    //        return fetchedUser.map(user -> new ResponseEntity<>(UserMapper.INSTANCE.mapUsertoUserDTO(user), HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
}
