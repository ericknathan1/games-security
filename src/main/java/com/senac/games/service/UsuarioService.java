package com.senac.games.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.senac.games.config.SecurityConfiguration;
import com.senac.games.dto.request.CriarUsuarioDTO;
import com.senac.games.dto.request.LoginUsuarioDTO;
import com.senac.games.dto.response.JwtTokenDto;
import com.senac.games.entity.Role;
import com.senac.games.entity.Usuario;
import com.senac.games.repository.UsuarioRepository;


@Service
public class UsuarioService {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SecurityConfiguration securityConfiguration;

    @Autowired
    private RoleService roleService;


    // Método responsável por autenticar um usuário e retornar um token JWT
    public JwtTokenDto authenticateUser(LoginUsuarioDTO loginRequest) {
        // Cria um objeto de autenticação com o email e a senha do usuário
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(loginRequest.getLogin(), loginRequest.getSenha());

        // Autentica o usuário com as credenciais fornecidas
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        // Obtém o objeto UserDetails do usuário autenticado
        UsuarioDetailsImpl userDetails = (UsuarioDetailsImpl) authentication.getPrincipal();

        // Gera um token JWT para o usuário autenticado
        return new JwtTokenDto(jwtTokenService.generateToken(userDetails));
    }

    // Método responsável por criar um usuário
    public void criarUsuario(CriarUsuarioDTO request) {
        List<Role> roles = roleService.getRolesByName(request.getRoles());

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(request.getNome());
        novoUsuario.setCpf(request.getCpf());
        novoUsuario.setDataNascimento(request.getDataNasc());
        novoUsuario.setStatus(1);
        novoUsuario.setLogin(request.getLogin()); 
        novoUsuario.setSenha(securityConfiguration.passwordEncoder().encode(request.getSenha()));
        novoUsuario.setRoles(roles);
        Usuario usuarioCriado = usuarioRepository.save(novoUsuario);
    }
}
