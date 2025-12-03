package view;

import controller.FuncionarioController; // Importa
import model.Funcionario; // Importa

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Tela de Gerenciamento (View)
 * Implementa Ler, Atualizar e Deletar
 */
public class TelaListaFuncionario extends JDialog {

    private JTable tabelaFuncionarios;
    private DefaultTableModel modeloTabela;
    private FuncionarioController controller; // Referência
    private List<Funcionario> listaDeFuncionarios;

    public TelaListaFuncionario(JFrame parent, FuncionarioController controller) {
        super(parent, "Gerenciamento de Funcionários", true);
        setSize(800, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        this.controller = controller; // Armazena

        // --- Painel da Tabela (Centro) ---
        JPanel panelTabela = new JPanel(new BorderLayout());
        panelTabela.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        String[] colunas = {"Matrícula", "Nome", "Cargo", "Salário", "Data Admissão"};
        
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tabelaFuncionarios = new JTable(modeloTabela);
        tabelaFuncionarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tabelaFuncionarios);
        panelTabela.add(scrollPane, BorderLayout.CENTER);

        // --- Painel de Botões (Sul) ---
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnEditar = new JButton("Editar Selecionado");
        JButton btnExcluir = new JButton("Excluir Selecionado");
        JButton btnAtualizar = new JButton("Atualizar Lista");
        JButton btnFechar = new JButton("Fechar");

        btnAtualizar.addActionListener(e -> carregarDadosTabela());
        btnExcluir.addActionListener(e -> excluirFuncionario());
        btnEditar.addActionListener(e -> editarFuncionario());
        btnFechar.addActionListener(e -> dispose());

        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnEditar);
        panelBotoes.add(btnExcluir);
        panelBotoes.add(btnFechar);

        add(panelTabela, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        carregarDadosTabela();
    }

    /**
     * Pede os dados ao Controller (Ler) e preenche a JTable.
     */
    private void carregarDadosTabela() {
        modeloTabela.setRowCount(0);

        // Pede a lista ao Controller
        listaDeFuncionarios = controller.listarFuncionarios();

        for (Funcionario f : listaDeFuncionarios) {
            Object[] linha = {
                    f.getMatricula(),
                    f.getNome(),
                    f.getCargo(),
                    String.format("%.2f", f.getSalario()),
                    f.getDataAdmissao()
            };
            modeloTabela.addRow(linha);
        }
    }

    /**
     * Exclui o funcionário selecionado (Deletar).
     */
    private void excluirFuncionario() {
        int linhaSelecionada = tabelaFuncionarios.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um funcionário.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja excluir?", "Confirmação",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (resposta == JOptionPane.YES_OPTION) {
            Funcionario fParaExcluir = listaDeFuncionarios.get(linhaSelecionada);
            listaDeFuncionarios.remove(fParaExcluir);
            
            // Pede ao controller para salvar a lista modificada
            controller.salvarListaCompleta(listaDeFuncionarios);
            
            carregarDadosTabela(); // Recarrega a tabela
            JOptionPane.showMessageDialog(this, "Funcionário excluído.");
        }
    }

    /**
     * Abre a tela de edição (Atualizar).
     */
    private void editarFuncionario() {
        int linhaSelecionada = tabelaFuncionarios.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um funcionário.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Funcionario fParaEditar = listaDeFuncionarios.get(linhaSelecionada);

        // Abre a tela de edição, passando o controller e o funcionário
        TelaEdicaoFuncionario telaEdicao = new TelaEdicaoFuncionario(
                (JFrame) getParent(), 
                controller,
                fParaEditar,
                listaDeFuncionarios // Passa a lista completa
        );
        telaEdicao.setVisible(true);

        // Após a tela de edição fechar, atualiza a tabela
        carregarDadosTabela();
    }
}