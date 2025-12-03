package view;

import controller.FuncionarioController;
import model.Funcionario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TelaEdicaoFuncionario extends JDialog {

    private JTextField txtMatricula;
    private JTextField txtNome;
    private JTextField txtCargo;
    private JTextField txtSalario;
    private JTextField txtDataAdmissao;
    
    private FuncionarioController controller;
    private Funcionario funcionarioParaEditar;
    private List<Funcionario> listaCompleta;

    public TelaEdicaoFuncionario(JFrame parent, FuncionarioController controller, Funcionario funcionario, List<Funcionario> lista) {
        super(parent, "Edição de Funcionário", true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        this.controller = controller;
        this.funcionarioParaEditar = funcionario;
        this.listaCompleta = lista;

        // painel para os campos do formulario
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelFormulario.add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        txtMatricula.setEditable(false);
        txtMatricula.setBackground(Color.LIGHT_GRAY);
        panelFormulario.add(txtMatricula);

        panelFormulario.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelFormulario.add(txtNome);

        panelFormulario.add(new JLabel("Cargo:"));
        txtCargo = new JTextField();
        panelFormulario.add(txtCargo);

        panelFormulario.add(new JLabel("Salário (ex: 2500.50):"));
        txtSalario = new JTextField();
        panelFormulario.add(txtSalario);

        panelFormulario.add(new JLabel("Data Admissão (dd/mm/aaaa):"));
        txtDataAdmissao = new JTextField();
        panelFormulario.add(txtDataAdmissao);

        preencherCampos();

        // painel botoes
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalvar = new JButton("Salvar Alterações");
        JButton btnCancelar = new JButton("Cancelar");

        btnSalvar.addActionListener(e -> salvarAlteracoes());
        btnCancelar.addActionListener(e -> dispose());

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);
    }

    private void preencherCampos() {
        txtMatricula.setText(funcionarioParaEditar.getMatricula());
        txtNome.setText(funcionarioParaEditar.getNome());
        txtCargo.setText(funcionarioParaEditar.getCargo());
        txtSalario.setText(String.format("%.2f", funcionarioParaEditar.getSalario()));
        txtDataAdmissao.setText(funcionarioParaEditar.getDataAdmissao());
    }

    private void salvarAlteracoes() {
        String nome = txtNome.getText().trim();
        String cargo = txtCargo.getText().trim();
        String salarioStr = txtSalario.getText().trim();
        String data = txtDataAdmissao.getText().trim();

        String resultado = controller.atualizarFuncionario(
                funcionarioParaEditar, nome, cargo, salarioStr, data
        );

        if (resultado.equals("SUCESSO")) {
            controller.salvarListaCompleta(listaCompleta);
            
            JOptionPane.showMessageDialog(this,
                    "Funcionário atualizado com sucesso!",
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