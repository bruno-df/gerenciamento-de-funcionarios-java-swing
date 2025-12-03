package view;

import controller.UsuarioController;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroUsuario extends JDialog {

    private JTextField txtNome;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private UsuarioController controller;

    public TelaCadastroUsuario(JFrame parent) {
        super(parent, "Novo Usuário do Sistema", true); // Modal
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        controller = new UsuarioController();

        // painel formulario
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelForm.add(new JLabel("Nome Completo:"));
        txtNome = new JTextField();
        panelForm.add(txtNome);

        panelForm.add(new JLabel("Login (Usuário):"));
        txtLogin = new JTextField();
        panelForm.add(txtLogin);

        panelForm.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        panelForm.add(txtSenha);

        // painel botoes
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalvar = new JButton("Criar Usuário");
        JButton btnCancelar = new JButton("Cancelar");

        btnSalvar.addActionListener(e -> salvarUsuario());
        btnCancelar.addActionListener(e -> dispose());

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        add(panelForm, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);
    }

    private void salvarUsuario() {
        String nome = txtNome.getText().trim();
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());

        String resultado = controller.cadastrarNovoUsuario(nome, login, senha);

        if (resultado.equals("SUCESSO")) {
            JOptionPane.showMessageDialog(this, 
                "Usuário '" + login + "' criado com sucesso!", 
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                resultado, 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}