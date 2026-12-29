package lk.gogen.backend.controller;

import jakarta.validation.Valid;
import lk.gogen.backend.dto.LoginRequest;
import lk.gogen.backend.dto.LoginResponse;
import lk.gogen.backend.service.LoginService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return loginService.login(request);
    }
}
