package model;

public class Usuario {
    private String login;
    private String senha;
    private String nomeCompleto;
    private boolean admin;

    public Usuario() {}

    public Usuario(String login, String senha, String nomeCompleto, boolean admin) {
        this.login = login;
        this.senha = senha;
        this.nomeCompleto = nomeCompleto;
        this.admin = admin;
    }

    // Getters e Setters
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public boolean isAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }
}