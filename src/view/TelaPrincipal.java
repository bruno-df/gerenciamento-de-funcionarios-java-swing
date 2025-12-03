package view;

import controller.FuncionarioController;
import util.SessaoUsuario;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {

    private FuncionarioController controller;

    public TelaPrincipal() {
        setTitle("Sistema de Gestão de Funcionários");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        this.controller = new FuncionarioController();

        JMenuBar menuBar = new JMenuBar();
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemLogout = new JMenuItem("Trocar Usuario / Logout");
        JMenuItem itemSair = new JMenuItem("Sair do sistema");
        JMenuItem itemNovoUsuario = new JMenuItem("Criar Novo Usuário...");
        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemChatbot = new JMenuItem("Chatbot Assistente");
        JMenu menuFuncionarios = new JMenu("Funcionários");
        JMenuItem itemCadastrar = new JMenuItem("Cadastrar Novo...");
        JMenu menuAdmin = new JMenu("Administração");
        
        itemCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaCadastroFuncionario telaCadastro = new TelaCadastroFuncionario(TelaPrincipal.this, controller);
                telaCadastro.setVisible(true);
            }
        });

        JMenuItem itemGerenciar = new JMenuItem("Listar / Gerenciar...");
        itemGerenciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaListaFuncionario telaLista = new TelaListaFuncionario(TelaPrincipal.this, controller);
                telaLista.setVisible(true);
            }
        });

        itemChatbot.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaChatbot chat = new TelaChatbot(TelaPrincipal.this);
                chat.setVisible(true);
            }
        });

        JMenuItem itemRelatorio = new JMenuItem("Relatório Simples...");
        itemRelatorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                 // Abre a tela de relatório, passando o "pai" (this) e o CONTROLLER
                TelaRelatorio telaRelatorio = new TelaRelatorio(TelaPrincipal.this, controller);
                telaRelatorio.setVisible(true);
            }
        });
        
        itemNovoUsuario.addActionListener(e -> {
            TelaCadastroUsuario telaUser = new TelaCadastroUsuario(TelaPrincipal.this);
            telaUser.setVisible(true);
        });
        
        itemLogout.addActionListener(e -> {
            // 1. Fecha a tela principal
            dispose(); 
            // 2. Abre a tela de login novamente
            new TelaLogin().setVisible(true);
        });
        
        itemSair.addActionListener(e -> System.exit(0));
        
        // Barra do menu
        menuBar.add(menuArquivo);
        menuBar.add(menuFuncionarios);
        
        if (util.SessaoUsuario.getUsuarioLogado().isAdmin()) {
            menuBar.add(menuAdmin);
        }
        
        menuBar.add(menuAjuda);
        
        // Menu Arquivo
        menuArquivo.add(itemLogout);
        menuArquivo.add(itemSair);

        //Menu Admin
        menuAdmin.add(itemNovoUsuario);
        
        // Menu Funcionarios
        menuFuncionarios.add(itemCadastrar);
        menuFuncionarios.add(itemGerenciar);
        menuFuncionarios.addSeparator();
        menuFuncionarios.add(itemRelatorio);
        
        // IA
        menuAjuda.add(itemChatbot);
        setJMenuBar(menuBar);
        add(new JLabel("Bem-vindo ao Sistema!", SwingConstants.CENTER));
    }
}