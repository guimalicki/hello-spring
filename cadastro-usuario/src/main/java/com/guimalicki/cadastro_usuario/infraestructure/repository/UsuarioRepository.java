package com.guimalicki.cadastro_usuario.infraestructure.repository;

import com.guimalicki.cadastro_usuario.infraestructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional <Usuario> findByEmail(String email);

    @Transactional //Caso de algum erro, não deleta do banco de dados
    void deleteByEmail(String email);
}
