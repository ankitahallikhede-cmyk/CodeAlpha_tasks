import javax.swing.*;
import java.awt.*;

public class ChatbotGUI {

    public static void main(String[] args) {

        ChatbotEngine bot = new ChatbotEngine();

        JFrame frame = new JFrame("AI Smart Chatbot");

        JTextArea chatArea = new JTextArea();

        JTextField inputField = new JTextField();

        JButton sendButton = new JButton("Send");

        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));

        chatArea.setBackground(Color.BLACK);

        chatArea.setForeground(Color.GREEN);

        chatArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(chatArea);

        frame.setLayout(null);

        frame.setSize(450,550);

        scroll.setBounds(20,20,390,350);

        inputField.setBounds(20,400,280,30);

        sendButton.setBounds(310,400,100,30);

        frame.add(scroll);

        frame.add(inputField);

        frame.add(sendButton);

        sendButton.addActionListener(e -> {

            String userText = inputField.getText();

            chatArea.append("You: " + userText + "\n");

            String response = bot.getResponse(userText);

            chatArea.append("Bot: " + response + "\n\n");

            inputField.setText("");
        });

        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
