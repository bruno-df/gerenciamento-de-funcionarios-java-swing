package util;

import model.Usuario;

public class SessaoUsuario {
    
    private static Usuario usuarioLogado;

    // Guarda o usuário quando ele faz login
    public static void setUsuarioLogado(Usuario usuario) {
        usuarioLogado = usuario;
    }

    // Recupera o usuário em qualquer lugar do sistema
    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }
}