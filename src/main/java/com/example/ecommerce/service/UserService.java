package com.example.ecommerce.service;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.Role;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void saveUser(User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        User savedUser = userRepository.save(user);

        // Create cart only for buyers
        if (savedUser.getRole() == Role.BUYER && savedUser.getCart() == null) {
            Cart cart = Cart.builder()
                .user(savedUser)
                .items(new ArrayList<>())
                .createdAt(LocalDateTime.now())
                .build();
            cartRepository.save(cart);
        }
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public void updateUser(User user) {
        if(user.getPassword()!=null && !user.getPassword().isEmpty()){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userRepository.save(user);
    }

    public void  delete(User user) {
        userRepository.delete(user);
    }

    public Optional<User> findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public Optional<User> findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public  Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> fundByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }
}
