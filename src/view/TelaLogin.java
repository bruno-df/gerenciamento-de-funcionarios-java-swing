package view;

import controller.UsuarioController;
import model.Usuario;
import util.SessaoUsuario;
import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private UsuarioController controller;

    public TelaLogin() {
        setTitle("Login - Sistema de Gestão");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        controller = new UsuarioController();

        // painel campos
        JPanel panelCampos = new JPanel(new GridLayout(3, 5, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelCampos.add(new JLabel("Usuário:"));
        txtLogin = new JTextField();
        panelCampos.add(txtLogin);

        panelCampos.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField(); // Campo que esconde os caracteres
        panelCampos.add(txtSenha);

        // painel botao
        JPanel panelBotao = new JPanel();
        JButton btnEntrar = new JButton("Entrar");
        
        btnEntrar.addActionListener(e -> fazerLogin());
        
        // enter = login
        txtSenha.addActionListener(e -> fazerLogin());

        panelBotao.add(btnEntrar);

        add(panelCampos, BorderLayout.CENTER);
        add(panelBotao, BorderLayout.SOUTH);
    }

    private void fazerLogin() {
        String login = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());

        Usuario usuarioLogado = controller.autenticar(login, senha);

        if (usuarioLogado != null) {
        	SessaoUsuario.setUsuarioLogado(usuarioLogado);
            TelaPrincipal telaPrincipal = new TelaPrincipal(); 
            telaPrincipal.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}