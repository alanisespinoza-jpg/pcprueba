package com.example.ol.Auth;

import com.example.ol.Exceptions.InvalidCredentialException;
import com.example.ol.Exceptions.UserAlreadyExistsExceptions;
import com.example.ol.Exceptions.UserNotFoundException;
import com.example.ol.Security.JwtService;
import com.example.ol.User.DTO.RequestLoginDTO;
import com.example.ol.User.DTO.RequestRegisterDTO;
import com.example.ol.User.DTO.ResponseLoginDTO;
import com.example.ol.User.DTO.ResponseRegisterDTO;
import com.example.ol.User.User;
import com.example.ol.User.UserRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public ResponseRegisterDTO register(RequestRegisterDTO dto){
        if(userRepository.existsByUsername(dto.getUsername()))
            throw new UserAlreadyExistsExceptions("Username ya registrado");

        if(userRepository.existsByEmail(dto.getEmail()))
            throw new UserNotFoundException("Email ya registrado");

        User user = modelMapper.map(dto, User.class);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);
        return modelMapper.map(user, ResponseRegisterDTO.class);
    }

    public ResponseLoginDTO login(RequestLoginDTO dto){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
        User user = userRepository.findByUsername(dto.getUsername()).orElseThrow(()-> new InvalidCredentialException("Credenciales Incorrectas"));

        String token =  jwtService.generateToken(user);
        ResponseLoginDTO response = new ResponseLoginDTO();
        response.setToken(token);
        response.setExpiredIn(360000);
        return response;

    }
}
