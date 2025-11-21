  import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MessageServiceTest {

    MessageService service;

    @BeforeEach
    public void setup() {
        service = new MessageService();
        service.populateArrays(TestDataLoader.loadTestData());
    }

    // SENT MESSAGES TEST
    @Test
    public void testSentMessagesPopulated() {
        assertEquals(
                "Did you get the cake?",
                service.sentMessages.get(0).getMessage()
        );

        assertEquals(
                "It is dinner time !",
                service.sentMessages.get(1).getMessage()
        );
    }

    // LONGEST MESSAGE TEST
    @Test
    public void testLongestMessage() {
        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                service.longestSentMessage()
        );
    }

    // SEARCH BY ID TEST
    @Test
    public void testSearchByID() {
        String id = service.sentMessages.get(1).getId();  // message 4
        Message result = service.searchByMessageID(id);

        assertEquals("It is dinner time !", result.getMessage());
    }

    // SEARCH BY RECIPIENT TEST
    @Test
    public void testSearchByRecipient() {
        var results = service.searchByRecipient("+27838884567");

        assertTrue(results.contains(
                "
        }
}
        }
        }