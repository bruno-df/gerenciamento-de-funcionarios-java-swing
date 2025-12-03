package controller;

import model.Usuario;
import repository.UsuarioRepository;
import java.util.List;

public class UsuarioController {

    private UsuarioRepository repository;

    public UsuarioController() {
        this.repository = new UsuarioRepository();
    }

    /**
     * Verifica login e senha.
     */
    public Usuario autenticar(String login, String senha) {
        List<Usuario> usuarios = repository.carregarUsuarios();
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login) && u.getSenha().equals(senha)) {
                return u;
            }
        }
        return null;
    }
    

    public String cadastrarNovoUsuario(String nome, String login, String senha) {
        if (nome.isEmpty() || login.isEmpty() || senha.isEmpty()) {
            return "Todos os campos são obrigatórios.";
        }
        
        List<Usuario> usuarios = repository.carregarUsuarios();
        
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                return "O login '" + login + "' já está em uso.";
            }
        }
        
        Usuario novo = new Usuario(login, senha, nome, false);
        
        usuarios.add(novo);
        repository.salvarUsuarios(usuarios);
        
        return "SUCESSO";
    }
}