package com.hotel.service;
import com.hotel.model.User;
import com.hotel.repository.UserRepository;
import com.hotel.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    public String register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRole()==null) user.setRole("ROLE_USER");
        userRepository.save(user);
        return "registered";
    }
    public String login(User user){
        var opt = userRepository.findByUsername(user.getUsername());
        if(opt.isPresent() && passwordEncoder.matches(user.getPassword(), opt.get().getPassword())){
            return jwtUtil.generateToken(opt.get().getUsername(), opt.get().getRole());
        }
        return "INVALID";
    }
}
