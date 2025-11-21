import java.util.*;

public class MessageService {

    public ArrayList<Message> sentMessages = new ArrayList<>();
    public ArrayList<Message> storedMessages = new ArrayList<>();
    public ArrayList<Message> disregardedMessages = new ArrayList<>();

    public ArrayList<String> messageHashes = new ArrayList<>();
    public ArrayList<String> messageIDs = new ArrayList<>();


    // Generate Unique Message ID
    public String generateMessageID() {
        return "MSG" + (int)(Math.random() * 10000000);
    }

    // Hashing Function
    public String hashMessage(String text) {
        int hash = 0;
        for (char c : text.toCharArray()) {
            hash = (hash << 5) - hash + (int)c;
        }
        return Integer.toString(hash);
    }

    // Populate Arrays
    public void populateArrays(List<Message> data) {
        for (Message m : data) {
            m.setId(generateMessageID());
            m.setHash(hashMessage(m.getMessage()));

            messageIDs.add(m.getId());
            messageHashes.add(m.getHash());

            switch (m.getFlag()) {
                case "Sent":
                    sentMessages.add(m);
                    break;
                case "Stored":
                    storedMessages.add(m);
                    break;
                case "Disregard":
                    disregardedMessages.add(m);
                    break;
            }
        }
    }

    // 2a. Display sender & recipient for sent messages
    public List<String> displaySenderRecipient() {
        ArrayList<String> results = new ArrayList<>();
        for (Message m : sentMessages) {
            results.add("Developer → " + m.getRecipient());
        }
        return results;
    }

    // 2b. Longest sent message
    public String longestSentMessage() {
        Message longest = sentMessages.get(0);
        for (Message m : sentMessages) {
            if (m.getMessage().length() > longest.getMessage().length()) {
                longest = m;
            }
        }
        return longest.getMessage();
    }

    // 2c. Search by Message ID
    public Message searchByMessageID(String id) {
        List<Message> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);
        all.addAll(disregardedMessages);

        for (Message m : all) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // 2d. Search messages for a recipient
    public List<String> searchByRecipient(String recipient) {
        List<String> results = new ArrayList<>();
        List<Message> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);

        for (Message m : all) {
            if (m.getRecipient().equals(recipient)) {
                results.add(m.getMessage());
            }
        }

        return results;
    }

    // 2e. Delete message by Hash
    public String deleteByHash(String hash) {
        List<List<Message>> arrays = Arrays.asList(
            sentMessages, storedMessages, disregardedMessages
        );

        for (List<Message> list : arrays) {
            Iterator<Message> it = list.iterator();
            while (it.hasNext()) {
                Message m = it.next();
                if (m.getHash().equals(hash)) {
                    it.remove();
                    return "Message \"" + m.getMessage() + "\" successfully deleted.";
                }
            }
        }

        return "Message not found.";
    }

    // 2f. Generate Report
    public List<String> displayReport() {
        List<String> report = new ArrayList<>();
        for (Message m : sentMessages) {
            report.add("Hash: " + m.getHash() +
                       " | Recipient: " + m.getRecipient() +
                       " | Message: " + m.getMessage());
        }
        return report;
    }
}
