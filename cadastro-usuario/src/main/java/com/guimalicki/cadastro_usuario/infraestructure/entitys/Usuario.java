package com.guimalicki.cadastro_usuario.infraestructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter //Getter pelo lombok
@Setter //Setter pelo lombok
@AllArgsConstructor //Contructors com todos argumentos
@NoArgsConstructor //Constructor vazio
@Builder
@Table(name = "usuario")
@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;

}
