package practice_2.security.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import practice_2.security.dto.LoginDTO;
import practice_2.security.dto.LoginResponseDTO;

@Service
public class LoginService {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JWTService jwtService;

    public LoginService(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, JWTService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginDTO dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.login(),
                        dto.password()
                )

        );

        final UserDetails userDetails = userDetailsService.loadUserByUsername(dto.login());

        final String token = jwtService.generateToken(userDetails);

        return new LoginResponseDTO(token);
    }
}
