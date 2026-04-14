import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatBotGUI {
    
    JFrame mainFrame;
    JTextArea chatLog;
    JTextField typedText;
    JButton btnSend;
    
    ChatBotLogic logic;

    public ChatBotGUI() {
        logic = new ChatBotLogic();
        
        mainFrame = new JFrame("My Chatbot");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(400, 500);
        mainFrame.setLocationRelativeTo(null);
        
        // setup the chat display
        chatLog = new JTextArea();
        chatLog.setEditable(false);
        chatLog.setLineWrap(true);
        // plain font
        chatLog.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JScrollPane scroll = new JScrollPane(chatLog);
        mainFrame.add(scroll, BorderLayout.CENTER);
        
        // bottom panel for typing and sending
        JPanel botPanel = new JPanel();
        botPanel.setLayout(new BorderLayout());
        
        typedText = new JTextField();
        btnSend = new JButton("Send"); // standard button, no weird colors this time
        
        botPanel.add(typedText, BorderLayout.CENTER);
        botPanel.add(btnSend, BorderLayout.EAST);
        
        mainFrame.add(botPanel, BorderLayout.SOUTH);
        
        // the action to do when clicked
        ActionListener doSend = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleInput();
            }
        };
        
        btnSend.addActionListener(doSend);
        typedText.addActionListener(doSend); // works when user presses enter
        
        chatLog.append("Bot: Hello! I'm online.\n\n");
    }

    private void handleInput() {
        String msg = typedText.getText().trim();
        if (msg.equals("")) {
            return;
        }
        
        // show what the user typed
        chatLog.append("You: " + msg + "\n");
        typedText.setText("");
        
        // get the bot's response
        String reply = logic.generateReply(msg);
        chatLog.append("Bot: " + reply + "\n\n");
        
        // scroll down
        chatLog.setCaretPosition(chatLog.getDocument().getLength());
    }

    public void launch() {
        mainFrame.setVisible(true);
    }
}
