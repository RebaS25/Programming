import java.util.ArrayList;
import java.util.List;

public class TestDataLoader {

    public static List<Message> loadTestData() {
        List<Message> data = new ArrayList<>();

        data.add(new Message("+27834557896",
                "Did you get the cake?",
                "Sent"));

        data.add(new Message("+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "Stored"));

        data.add(new Message("+27834484567",
                "Yohoooo, I am at your gate.",
                "Disregard"));

        data.add(new Message("0838884567",
                "It is dinner time !",
                "Sent"));

        data.add(new Message("+27838884567",
                "Ok, I am leaving without you.",
                "Stored"));

        return data;
    }
}
