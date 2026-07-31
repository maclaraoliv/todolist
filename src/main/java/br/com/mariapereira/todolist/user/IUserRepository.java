package br.com.mariapereira.todolist.user;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

//Na interface temos a definição dos metodos
//<Objeto/Atributo, tipo de Id>
public interface IUserRepository extends JpaRepository<UserModel, UUID>{ //"<>" Significa que a classe recebe um generated (atributos mais dinamicos) representando UserModel
    UserModel findByUsername(String username); //FindyBy procura o atributo username do tipo UserModel
    //Ou seja, ele vai entender que precisa usar um select para buscar a coluna username
}
