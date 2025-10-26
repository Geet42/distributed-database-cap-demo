package com.distributedlabs.DistributedDatabase.service;

import com.distributedlabs.DistributedDatabase.dto.UserProfileDto;
import com.distributedlabs.DistributedDatabase.model.UserProfile;
import com.distributedlabs.DistributedDatabase.repository.UserProfileRepository;
import com.distributedlabs.DistributedDatabase.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final ModelMapper modelMapper;

    public UserProfileService(UserProfileRepository repo, ModelMapper modelMapper) {
        this.userProfileRepository = repo;
        this.modelMapper = modelMapper;
    }

    public Optional<UserProfileDto> getByUserId(String userId) {
        return userProfileRepository.findByUserId(userId)
                .map(user -> modelMapper.map(user, UserProfileDto.class));
    }

    public List<UserProfileDto> getAll() {
        return userProfileRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserProfileDto.class))
                .collect(Collectors.toList());
    }

    public UserProfileDto create(UserProfileDto dto) {
        UserProfile entity = modelMapper.map(dto, UserProfile.class);
        return modelMapper.map(userProfileRepository.save(entity), UserProfileDto.class);
    }

    public void delete(String id) {
        if (!userProfileRepository.existsById(id))
            throw new ResourceNotFoundException("User not found with id: " + id);
        userProfileRepository.deleteById(id);
    }
}
