import java.util.Random;
import java.util.regex.Pattern;

public class Message {
    // unified fields to satisfy the project's different usages
    private String id;           // used by MessageService as getId()/setId()
    private int numSent = 0;     // sequence number when used by QuickChatGUI
    private String recipient;
    private String message;
    private String flag;         // used for stored/disregarded marker
    private String hash;
    private String status;       // SENT, DISCARDED, STORED

    // Constructors to match both usages in the repo
    // QuickChatGUI uses: new Message(int numSent, String recipient, String messageText)
    public Message(int numSent, String recipient, String messageText) {
        this.numSent = numSent;
        this.recipient = recipient;
        this.message = messageText;
        this.id = generateRandom10DigitId();
        this.hash = createMessageHash();
    }

    // MessageService/TestData path uses: new Message(String recipient, String message, String flag)
    public Message(String recipient, String message, String flag) {
        this.recipient = recipient;
        this.message = message;
        this.flag = flag;
    }

    // Generate a random 10-digit numeric ID (string). Allow leading zeros.
    private String generateRandom10DigitId() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(r.nextInt(10));
        }
        return sb.toString();
    }

    // Check that id is numeric and not more than 10 characters
    public boolean checkMessageID() {
        if (id == null) return false;
        if (id.length() > 10) return false;
        return Pattern.matches("\\d{1,10}", id);
    }

    // Validate recipient format (same logic as original)
    public int checkRecipientCell() {
        if (recipient == null) return -1;
        String r = recipient.trim();
        if (r.startsWith("+")) {
            String digits = r.substring(1);
            if (digits.matches("\\d{9,13}")) return r.length();
            else return -1;
        } else if (r.startsWith("0")) {
            String digits = r.substring(1);
            if (digits.matches("\\d{9}")) return r.length();
            else return -1;
        } else {
            return -1;
        }
    }

    // Create message hash: first two digits of id : numSent : first+last words of message (uppercased, no spaces)
    public String createMessageHash() {
        String idPart = (id != null && id.length() >= 2) ? id.substring(0, 2) : (id == null ? "00" : String.format("%02d", Integer.parseInt(id)));
        String numPart = String.valueOf(numSent);

        String cleaned = (message == null ? "" : message.trim());
        if (cleaned.isEmpty()) {
            return (idPart + ":" + numPart + ":").toUpperCase();
        }
        String[] words = cleaned.split("\\s+");
        String first = words[0].replaceAll("[^A-Za-z0-9]", "");
        String last = words[words.length - 1].replaceAll("[^A-Za-z0-9]", "");
        String fl = (first + last).toUpperCase();
        return String.format("%s:%s:%s", idPart, numPart, fl);
    }

    // Interpret user action and set status accordingly
    public String sentMessage(String action) {
        String a = action == null ? "" : action.trim().toLowerCase();
        switch (a) {
            case "send":
            case "s":
            case "1":
                status = "SENT";
                return "Message successfully sent.";
            case "discard":
            case "d":
            case "2":
                status = "DISCARDED";
                return "Press 0 to delete message.";
            case "store":
            case "st":
            case "3":
                status = "STORED";
                return "Message successfully stored.";
            default:
                return "Unknown action.";
        }
    }

    // Provide a displayable representation (preserve exact string labels)
    public String printMessages() {
        StringBuilder sb = new StringBuilder();
        sb.append("Message ID: ").append(id == null ? "" : id).append("\n");
        sb.append("Message Hash: ").append(hash == null ? "" : hash).append("\n");
        sb.append("Recipient: ").append(recipient == null ? "" : recipient).append("\n");
        sb.append("Message: ").append(message == null ? "" : message).append("\n");
        sb.append("Status: ").append(status == null ? "UNKNOWN" : status).append("\n");
        return sb.toString();
    }

    public int returnTotalMessages() {
        return numSent + 1;
    }

    // Getters and setters used across the codebase
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public String getFlag() { return flag; }

    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }

    public String getStatus() { return status; }

    // Additional getters to match earlier names (if any code expects them)
    public String getMessageId() { return id; }
    public int getNumSent() { return numSent; }
    public String getMessageText() { return message; }
    public String getMessageHash() { return hash; }
}
