package com.UnMagd.servicioMedico.security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.UnMagd.servicioMedico.exceptions.BusinessException;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.security.domine.AppUser;
import com.UnMagd.servicioMedico.security.domine.Role;
import com.UnMagd.servicioMedico.security.repository.AppUserRepository;
import com.UnMagd.servicioMedico.security.dto.AuthDtos.AuthResponse;
import com.UnMagd.servicioMedico.security.dto.AuthDtos.LoginRequest;
import com.UnMagd.servicioMedico.security.dto.AuthDtos.RegisterRequest;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AppUserRepository usersRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        
        if (usersRepository.existsByEmailIgnoreCase(request.email())) {
            throw new BusinessException("El correo ya está registrado");
        }

        Set<Role> roles = Optional.ofNullable(request.roles())
                .filter(r -> !r.isEmpty())
                .orElseGet(() -> Set.of(Role.PATIENT));

        AppUser user = AppUser.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .roles(roles)
                .build();

        usersRepository.save(user);

        UserDetails principal = User.withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(roles.stream().map(Enum::name).toArray(String[]::new))
                .build();

        String token = jwtService.generateToken(principal, Map.of("roles", roles));
        
        return new AuthResponse(token, "Bearer", jwtService.getExpirationSeconds()); 
    }

    public AuthResponse login(LoginRequest request) {
        
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        
        AppUser user = usersRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
                
        UserDetails principal = User.withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(user.getRoles().stream().map(Enum::name).toArray(String[]::new))
                .build();
                
        String token = jwtService.generateToken(principal, Map.of("roles", user.getRoles()));
        
        return new AuthResponse(token, "Bearer", jwtService.getExpirationSeconds());
    }
}
