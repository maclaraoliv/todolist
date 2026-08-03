package br.com.mariapereira.todolist.filter;

import br.com.mariapereira.todolist.task.TaskController;
import br.com.mariapereira.todolist.user.IUserRepository;

import java.io.IOException;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component //Peço para o Spring gerenciar o component. Caso contrario, o Spring não sabe que tem que passar pelo filter
public class FilterTaskAuth extends OncePerRequestFilter{

    @Autowired
    private IUserRepository userRepository;

    private final TaskController taskController;

    FilterTaskAuth(TaskController taskController) {
        this.taskController = taskController;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

                var servletPath = request.getServletPath();

                if(servletPath.startsWith("/tasks/")){ //rotas; Falo que o serveletpath começa com /tasks, para contemplar os path que tbm tenham id

                    // Pega a autenticação (usuario e senha)
                    var authorization = request.getHeader("Authorization");

                    var authEncoded = authorization.substring("Basic".length()).trim(); //Extrai uma parte do texto criptografado do Basic

                    byte[] authDecode = Base64.getDecoder().decode(authEncoded);

                    var authString = new String(authDecode);

                    String[] credentials = authString.split(":"); //separa a string em dois pontos (cada um fica em uma linha)
                    String username = credentials[0]; //informo que o usuario estara na posição 0
                    String password = credentials[1]; //informo que a senha estara na posição 1
                
                // Valida usuario
                var user = this.userRepository.findByUsername(username); //se o usuario existir, valida a senha, se não existir gera erro
                if(user == null){
                response.sendError(401);
        } else{

          // Valida senha
          var passwordVerify = BCrypt.verifyer().verify(password.toCharArray(), user.getPassword());
          if(passwordVerify.verified){

            // Segue a rota se os passos anteriores estiver tudo OK
            request.setAttribute("idUser", user.getId()); //forçando que o atributo set o ID do usuario e no controller recupera as info
            filterChain.doFilter(request, response);
          } else {
            response.sendError(401);
          }

        }

      } else {
        filterChain.doFilter(request, response);
    }
 }

}
