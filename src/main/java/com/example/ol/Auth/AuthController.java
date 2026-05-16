package com.example.ol.Auth;

import com.example.ol.User.DTO.RequestLoginDTO;
import com.example.ol.User.DTO.RequestRegisterDTO;
import com.example.ol.User.DTO.ResponseLoginDTO;
import com.example.ol.User.DTO.ResponseRegisterDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<ResponseRegisterDTO> register(@Valid @RequestBody RequestRegisterDTO dto){
        return ResponseEntity.status(201).body(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseLoginDTO> register(@Valid @RequestBody RequestLoginDTO dto){
        return ResponseEntity.ok(authService.login(dto));
    }

}
