package com.chodofood.service;

import com.chodofood.dto.*;
import com.chodofood.entity.User;
import com.chodofood.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    
    public AuthResponse login(AuthRequest request) {
        // Tìm user theo email hoặc username
        User user = userRepository.findByEmail(request.getEmail())
            .or(() -> userRepository.findByUsername(request.getEmail()))
            .orElseThrow(() -> new RuntimeException("Email/username hoặc mật khẩu không đúng"));
        
        // Kiểm tra password (so sánh trực tiếp, không mã hóa)
        if (!request.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Email/username hoặc mật khẩu không đúng");
        }
        
        // Chuyển đổi sang DTO
        UserDTO userDTO = modelMapper.map(user, UserDTO.class);
        
        // Trả về response với userId
        return new AuthResponse(user.getId(), userDTO);
    }
    
    public UserDTO register(RegisterRequest request) {
        // Kiểm tra email đã tồn tại
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng");
        }
        
        // Kiểm tra username đã tồn tại
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username đã được sử dụng");
        }
        
        // Validate password
        if (request.getPassword().length() < 6) {
            throw new RuntimeException("Mật khẩu phải có ít nhất 6 ký tự");
        }
        
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Mật khẩu xác nhận không khớp");
        }
        
        // Tạo user mới (lưu password plain text)
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // Lưu trực tiếp
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        
        User savedUser = userRepository.save(user);
        
        return modelMapper.map(savedUser, UserDTO.class);
    }
    
    public UserDTO getCurrentUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return modelMapper.map(user, UserDTO.class);
    }
}