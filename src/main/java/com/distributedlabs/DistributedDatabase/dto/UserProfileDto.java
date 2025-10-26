package com.distributedlabs.DistributedDatabase.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {
    private String id;

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Username cannot be empty")
    private String username;

    @Email(message = "Enter a valid email")
    private String email;

    private String lastLoginTime;
}
