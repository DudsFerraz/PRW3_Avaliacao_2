package practice_2.security.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import practice_2.security.dto.LoginDTO;
import practice_2.security.dto.LoginResponseDTO;
import practice_2.security.services.LoginService;

@RestController
@RequestMapping("login")
public class AccountController {
    private final LoginService loginService;

    public AccountController(LoginService loginService) {
        this.loginService = loginService;
    }

    public LoginResponseDTO login(@Valid LoginDTO dto) {
        return loginService.login(dto);
    }
}
