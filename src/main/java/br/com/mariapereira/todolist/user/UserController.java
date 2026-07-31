package br.com.mariapereira.todolist.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.favre.lib.crypto.bcrypt.BCrypt;

/** Revisando os conceitos
* CLASS
* INTERFACE 
* ENUM
* --- --- --- --- ---
* Revisando conceitos retorno
 * DATE - data
 * CHAR (a/b)
 * INTEGER - numeros inteiros
 * DOUBLE - numeros 0.0000
*/

/**
     * METODOS HTTP
     * *GET - Retorna um ou mais registros
     * *POST - Cria um novo registro
     * *PUT - Atualiza tudo de um registro
     * *PATCH - Atualiza alguns campos de um registro
     * 
     * O create vem através do metodo do tipo POST
    **/

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired //Spring instanciando e gerenciando o ciclo de vida do userRepository
    private IUserRepository userRepository; //Pedindo para o Spring Gerenciar o metodo 

    /**
    * Body da requisição
    * Uso o @RequestBody para dizer que a requisição (UserModel) vai dentro do body
    * Assim o Spring Boot entende (por causa das anotações)
    **/

    @PostMapping("/") // "/" para rodar a aplicação
    public ResponseEntity create(@RequestBody UserModel userModel){
        var user = this.userRepository.findByUsername(userModel.getUsername());

        if(user != null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario já existente!");
            //procura um usuario e retorna mensagem de erro e status code
        }

        var passwordHashred = BCrypt.withDefaults().hashToString(12, userModel.getPassword().toCharArray());

        userModel.setPassword(passwordHashred);

        var userCreated = this.userRepository.save(userModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreated);
    }
}