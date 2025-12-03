package view;

import controller.FuncionarioController; // Importa

import javax.swing.*;
import java.awt.*;

/**
 * Tela de Relatório (View)
 * Pede os dados ao Controller e apenas os exibe.
 */
public class TelaRelatorio extends JDialog {

    private JTextArea areaRelatorio;
    private FuncionarioController controller;

    public TelaRelatorio(JFrame parent, FuncionarioController controller) {
        super(parent, "Relatório Simples de Funcionários", true);
        setSize(450, 350);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        this.controller = controller;

        areaRelatorio = new JTextArea();
        areaRelatorio.setEditable(false);
        areaRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaRelatorio.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(areaRelatorio);
        add(scrollPane, BorderLayout.CENTER);

        gerarRelatorio();
    }

    /**
     * Pede os dados ao Controller e formata a exibição.
     */
    private void gerarRelatorio() {
        // 1. Pede os dados ao Controller
        String[] dados = controller.gerarDadosRelatorio();

        // 2. Trata a resposta
        if (dados == null) {
            areaRelatorio.setText("Nenhum funcionário cadastrado.");
            return;
        }

        // 3. Formata a exibição
        String total = dados[0];
        String soma = dados[1];
        String media = dados[2];

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("--Relatorio de Funcionarios--\n\n");
        relatorio.append(String.format("Total de Funcionários: %s\n", total));
        relatorio.append(String.format("Soma Total dos Salários: R$ %s\n", soma));
        relatorio.append(String.format("Média Salarial: R$ %s\n", media));
        relatorio.append("\n--Fim Relatorio--");

        areaRelatorio.setText(relatorio.toString());
    }
}