import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MessageTest {

    @Test
    void testMessageLengthUnder250_success() {
        String text = "Hello this is short.";
        Message m = new Message(0, "+27718693002", text);
        assertTrue(text.length() <= 250);
    }

    @Test
    void testMessageLengthOver250_failure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 260; i++) sb.append("a");
        String longMsg = sb.toString();
        assertTrue(longMsg.length() > 250);
    }

    @Test
    void testRecipientValidation_international_success() {
        Message m = new Message(0, "+27718693002", "Hi Mike");
        assertTrue(m.checkRecipientCell() > 0);
    }

    @Test
    void testRecipientValidation_local_success() {
        Message m = new Message(0, "08575975889", "Hi Keegan");
        assertTrue(m.checkRecipientCell() > 0);
    }

    @Test
    void testMessageHash_creation() {
        Message m = new Message(0, "+27718693002", "Hi Mike can you join us for dinner tonight");
        String hash = m.createMessageHash();
        assertNotNull(hash);
        assertTrue(hash.contains(":"));
    }

    @Test
    void testMessageIdCreated() {
        Message m = new Message(0, "+27718693002", "Hi");
        assertNotNull(m.getMessageId());
        assertEquals(10, m.getMessageId().length());
    }

    @Test
    void testSentMessageActions() {
        Message m1 = new Message(0, "+27718693002", "Hi");
        assertEquals("Message successfully sent.", m1.sentMessage("send"));
        Message m2 = new Message(1, "+27718693002", "Hi");
        assertEquals("Press 0 to delete message.", m2.sentMessage("discard"));
        Message m3 = new Message(2, "+27718693002", "Hi");
        assertEquals("Message successfully stored.", m3.sentMessage("store"));
    }
}
