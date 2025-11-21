import javax.swing.*;
import java.util.*;

public class QuickChat {
    private static final String WELCOME = "Welcome to QuickChat.";
    private static final String JSON_FILE = "messages.json";
    private static List<Message> sessionMessages = new ArrayList<>();
    private static int sequenceCounter = 0; // message sequence number (0-based)

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, WELCOME, "QuickChat", JOptionPane.INFORMATION_MESSAGE);

        int capacity = askNumMessages();

        while (true) {
            String[] options = {"Send Messages", "Show recently sent messages (Coming Soon.)", "Quit"};
            int choice = JOptionPane.showOptionDialog(null, "Choose an option:", "QuickChat Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            if (choice == 0) { // Send Messages
                for (int i = 0; i < capacity; i++) {
                    String recipient = JOptionPane.showInputDialog("Enter recipient (e.g., +27718693002):");
                    String messageText = JOptionPane.showInputDialog("Enter message (max 250 characters):");

                    if (messageText.length() > 250) {
                        JOptionPane.showMessageDialog(null, "Message exceeds 250 characters, please reduce size.");
                        i--; // allow re-entry for this index
                        continue;
                    }

                    Message m = new Message(sequenceCounter, recipient, messageText);

                    if (!m.checkMessageID()) {
                        JOptionPane.showMessageDialog(null, "Generated Message ID invalid. Regenerating...");
                    }

                    if (m.checkRecipientCell() == -1) {
                        JOptionPane.showMessageDialog(null, "Invalid recipient number.");
                        i--;
                        continue;
                    }

                    String action = JOptionPane.showInputDialog("Choose: 1) Send Message  2) Discard Message  3) Store Message");
                    String resp = m.sentMessage(action);

                    if (m.getStatus().equals("STORED")) {
                        // Store to JSON file
                        MessageStore.storeMessageToJson(m);
                    } else if (m.getStatus().equals("SENT")) {
                        sessionMessages.add(m);
                    }

                    JOptionPane.showMessageDialog(null, m.printMessages(), "Message Sent", JOptionPane.INFORMATION_MESSAGE);
                    sequenceCounter++;
                }

                JOptionPane.showMessageDialog(null, "Total messages sent: " + sessionMessages.size());
            } else if (choice == 1) {
                JOptionPane.showMessageDialog(null, "Coming Soon.");
            } else if (choice == 2) {
                break;
            }
        }
    }

    private static int askNumMessages() {
        String input = JOptionPane.showInputDialog("Define how many messages you wish to enter:");
        return Integer.parseInt(input);
    }
}
