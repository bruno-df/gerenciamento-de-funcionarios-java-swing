package view;

import controller.FuncionarioController;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroFuncionario extends JDialog {

    private JTextField txtMatricula;
    private JTextField txtNome;
    private JTextField txtCargo;
    private JTextField txtSalario;
    private JTextField txtDataAdmissao;
    
    private FuncionarioController controller;

    public TelaCadastroFuncionario(JFrame parent, FuncionarioController controller) {
        super(parent, "Cadastro de Funcionário", true);
        
        setLayout(new BorderLayout());
        this.controller = controller;

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelFormulario.add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField(15);
        panelFormulario.add(txtMatricula);

        panelFormulario.add(new JLabel("Nome:"));
        txtNome = new JTextField(15);
        panelFormulario.add(txtNome);

        panelFormulario.add(new JLabel("Cargo:"));
        txtCargo = new JTextField(15);
        panelFormulario.add(txtCargo);

        panelFormulario.add(new JLabel("Salário (ex: 2500.50):"));
        txtSalario = new JTextField(15);
        panelFormulario.add(txtSalario);

        panelFormulario.add(new JLabel("Data Admissão (dd/mm/aaaa):"));
        txtDataAdmissao = new JTextField(15);
        panelFormulario.add(txtDataAdmissao);

        // painel botoes
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");

        btnSalvar.addActionListener(e -> salvarFuncionario());
        btnCancelar.addActionListener(e -> dispose());

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        pack();
        
        setLocationRelativeTo(parent);
    }

    private void salvarFuncionario() {
        String matricula = txtMatricula.getText().trim();
        String nome = txtNome.getText().trim();
        String cargo = txtCargo.getText().trim();
        String salarioStr = txtSalario.getText().trim();
        String data = txtDataAdmissao.getText().trim();

        String resultado = controller.cadastrarFuncionario(matricula, nome, cargo, salarioStr, data);

        if (resultado.equals("SUCESSO")) {
            JOptionPane.showMessageDialog(this,
                    "Funcionário cadastrado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    resultado,
                    "Erro de Validação",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}