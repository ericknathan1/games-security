package com.senac.games.dto.response;

import com.senac.games.entity.Role;

import java.time.LocalDate;
import java.util.List;

public class UsuarioDTOResponse {
    private Integer id;
    private String nome;
    private String cpf;
    private LocalDate dataNasc;
    private String  login;
    private List<Role> roles;
}
