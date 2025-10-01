package com.senac.games.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senac.games.entity.Role;
import com.senac.games.entity.RoleName;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer>  {

    Role findByName(RoleName name);
}
