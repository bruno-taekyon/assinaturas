package br.com.globo.assinaturas.controller;

import br.com.globo.assinaturas.dto.LoginRequestDTO;
import br.com.globo.assinaturas.dto.LoginResponseDTO;
import br.com.globo.assinaturas.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthenticationManager authManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthController authController;

    private LoginRequestDTO requestDTO;
    private Authentication authentication;
    private UserDetails userDetails;

    @BeforeEach
    void setup() {
        requestDTO = new LoginRequestDTO();
        requestDTO.setEmail("bruno@gmail.com");
        requestDTO.setSenha("admin123");

        userDetails = mock(UserDetails.class);
        authentication = mock(Authentication.class);

        when(authentication.getPrincipal()).thenReturn(userDetails);
    }

    @Test
    void deveRetornarTokenAoLogar() {
        when(authManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authentication);

        when(jwtService.generateToken(userDetails)).thenReturn("TOKEN123");

        LoginResponseDTO response = authController.login(requestDTO);

        assertNotNull(response);
        assertEquals("TOKEN123", response.getToken());

        verify(authManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtService).generateToken(userDetails);
    }
}
