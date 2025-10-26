package com.distributedlabs.DistributedDatabase.controller;

import com.distributedlabs.DistributedDatabase.dto.UserProfileDto;
import com.distributedlabs.DistributedDatabase.service.UserProfileService;
import com.distributedlabs.DistributedDatabase.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileDto> getUserById(@PathVariable String userId) {
        Optional<UserProfileDto> user = userProfileService.getByUserId(userId);
        return user.map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
    }

    @GetMapping
    public ResponseEntity<List<UserProfileDto>> getAllUsers() {
        return ResponseEntity.ok(userProfileService.getAll());
    }

    @PostMapping
    public ResponseEntity<UserProfileDto> createUser(@RequestBody @Valid UserProfileDto dto) {
        UserProfileDto saved = userProfileService.create(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
