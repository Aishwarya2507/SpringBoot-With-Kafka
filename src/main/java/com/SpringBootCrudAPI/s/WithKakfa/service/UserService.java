package com.SpringBootCrudAPI.s.WithKakfa.service;

import com.SpringBootCrudAPI.s.WithKakfa.model.User;
import com.SpringBootCrudAPI.s.WithKakfa.producer.KafkaProducerService;
import com.SpringBootCrudAPI.s.WithKakfa.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final KafkaProducerService kafkaProducerService;

    public UserService(UserRepository userRepository, KafkaProducerService kafkaProducerService){
        this.userRepository = userRepository;
        this.kafkaProducerService = kafkaProducerService;
    }

    // Create New User:
    public User createUser(User user){
        User saved = userRepository.save(user);
        kafkaProducerService.sendEvent("User Created: " + saved.toString());
        return saved;
    }

    // Get All Users List:
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    // Get User By ID:
    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not Found"));
    }

    // Update User By ID:
    public User updateUser(Long id, User userDetails){
        User existing = getUserById(id);
        existing.setName(userDetails.getName());
        existing.setEmail(userDetails.getEmail());
        existing.setCity(userDetails.getCity());
        User updated = userRepository.save(existing);
        kafkaProducerService.sendEvent("User Updated: " + updated.toString());
        return  updated;
    }

    // Delete User By ID:
    public String deleteUser(Long id){
        userRepository.deleteById(id);
        kafkaProducerService.sendEvent("User Deleted with ID: " + id);
        return "User Deleted Successfully!";
    }


}
