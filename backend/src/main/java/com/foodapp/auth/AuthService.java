package com.foodapp.auth;
import com.foodapp.model.User;
import com.foodapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    public User findByEmail(String email) { return userRepo.findByEmail(email); }
    public boolean emailExists(String email) { return userRepo.existsByEmail(email); }
    public User save(User user) { return userRepo.save(user); }
}
