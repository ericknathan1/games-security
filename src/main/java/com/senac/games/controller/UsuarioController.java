package com.senac.games.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senac.games.dto.request.CriarUsuarioDTO;
import com.senac.games.dto.request.LoginUsuarioDTO;
import com.senac.games.dto.response.JwtTokenDto;
import com.senac.games.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ModelMapper modelMapper;

    @PostMapping("/criar")
    public ResponseEntity<Void> criarUsuario(@Valid @RequestBody CriarUsuarioDTO request){
        usuarioService.criarUsuario(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtTokenDto> logarUsuario(@Valid @RequestBody LoginUsuarioDTO loginUsuarioDTO){
        JwtTokenDto token = usuarioService.authenticateUser(loginUsuarioDTO);
        return new ResponseEntity<>(token,HttpStatus.OK);
    }
}
