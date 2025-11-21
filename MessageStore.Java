import com.google.gson.*;
import java.io.*;
import java.util.*;

public class MessageStore {
    private static final String JSON_FILE = "messages.json";

    public static void storeMessageToJson(Message m) {
        List<Message> existingMessages = readMessagesFromJson();
        existingMessages.add(m);
        try (Writer writer = new FileWriter(JSON_FILE)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(existingMessages, writer);
        }
    }
}