package view;

import service.GeminiService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaChatbot extends JDialog {

    private JTextArea areaChat;
    private JTextField campoMensagem;
    private JButton btnEnviar;
    
    private GeminiService aiService;

    public TelaChatbot(JFrame parent) {

        super(parent, "Assistente Virtual (Gemini)", false);
        setSize(450, 550);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        aiService = new GeminiService();

        areaChat = new JTextArea();
        areaChat.setEditable(false);
        areaChat.setLineWrap(true);
        areaChat.setWrapStyleWord(true);
        areaChat.setFont(new Font("SansSerif", Font.PLAIN, 14));
        areaChat.setMargin(new Insets(10, 10, 10, 10));
        
        areaChat.append("Gemini: Olá! Sou o teu assistente virtual inteligente. Em que posso ajudar hoje?\n\n");

        JScrollPane scrollPane = new JScrollPane(areaChat);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelInput = new JPanel(new BorderLayout());
        campoMensagem = new JTextField();
        campoMensagem.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        btnEnviar = new JButton("Enviar");
        btnEnviar.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnEnviar.setBackground(new Color(70, 130, 180));
        btnEnviar.setForeground(Color.WHITE);

        panelInput.add(campoMensagem, BorderLayout.CENTER);
        panelInput.add(btnEnviar, BorderLayout.EAST);
        panelInput.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        add(panelInput, BorderLayout.SOUTH);

        ActionListener enviarAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enviarPergunta();
            }
        };

        btnEnviar.addActionListener(enviarAction);
        campoMensagem.addActionListener(enviarAction);
    }

    private void enviarPergunta() {
        String texto = campoMensagem.getText().trim();
        if (texto.isEmpty()) return;

        areaChat.append("Você: " + texto + "\n");
        
        campoMensagem.setText("");
        campoMensagem.setEnabled(false);
        btnEnviar.setEnabled(false);
        btnEnviar.setText("Pensando...");

        new Thread(() -> {
            
            String resposta = aiService.enviarMensagem(texto);
            
            SwingUtilities.invokeLater(() -> {
                areaChat.append("\nGemini: " + resposta + "\n\n");
                
                areaChat.setCaretPosition(areaChat.getDocument().getLength());
                
                campoMensagem.setEnabled(true);
                btnEnviar.setEnabled(true);
                btnEnviar.setText("Enviar");
                campoMensagem.requestFocus();
            });
            
        }).start();
    }
}