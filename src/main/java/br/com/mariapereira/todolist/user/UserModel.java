package br.com.mariapereira.todolist.user;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

//Project lombok que já cria os getts e setts automaticamente
//Da para colocar também somente em algum atributo especifico, basta colocar o @[...] em cima
//do atributo desejado

//import lombok.Getter;
//import lombok.Setter;

//@Setter
//@Getter

@Data
@Entity(name = "tb_users") 
public class UserModel { //Quero que meu UserModel seja conhecido como a minha tabela, por isso o Entity
    
    @Id //É necessario para informar o Banco de Dados que o id é uma chave primaria
    @GeneratedValue(generator = "UUID")//Pedindo para Spring Data JPA gerenciar o ID
    private UUID id; //UUID é um identificador unico, criando a chave primaria
   
    // @Column(name = "Usuario") - Exemplo. Nesse caso, tenho o atributo username, mas o banco de dados mapearia por Usuarios
    @Column(unique = true) //Unique - No Banco de Dados significa que o username vai ter uma restrição, ou seja, será um atributo unico
    private String username;
    private String name;
    private String password;

    @CreationTimestamp
    private LocalDateTime createdAt; //Define quando meu Banco de Dados foi criado de forma automatica
    
}