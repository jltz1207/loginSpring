package com.codewithmosh.store.service;

import com.codewithmosh.store.model.User;
import com.codewithmosh.store.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User register(User user){
        return userRepository.save(user);
    }

    public void delete(Long id){
        userRepository.deleteById(id);
    }

    public User edit(User updateUser) {
            Long userId = updateUser.getId();
            if (userId == null || updateUser.getEmail() == null) {
                throw new IllegalArgumentException("User ID or Email cannot be null");
            }
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
            user.setName(updateUser.getName());
            user.setEmail(updateUser.getEmail());
            user.setPhone(updateUser.getPhone());
            user.setUpdatedAt(LocalDateTime.now());
            return userRepository.save(user);
    }
}
