import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class MessageAppTest {

    private Login login;
    private Message message;

    @BeforeEach
    void setUp() {
        login = new Login();
        Message.resetCounter();
    }

    // === PART 1: LOGIN TESTS ===
    @Test
    void testUsernameCorrectlyFormatted() {
        assertTrue(login.checkUsername("kyl_1"));
    }

    @Test
    void testUsernameIncorrectlyFormatted() {
        assertFalse(login.checkUsername("kyle!!!!!!!"));
    }

    @Test
    void testPasswordMeetsComplexity() {
        assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    void testPasswordDoesNotMeetComplexity() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    void testLoginSuccessful() {
        login.registerUser("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!");
        String result = login.loginUser("kyl_1", "Ch&&sec@ke99!");
        assertTrue(result.contains("Welcome back"));
        assertTrue(login.isLoggedIn());
    }

    @Test
    void testLoginFailed() {
        login.registerUser("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!");
        String result = login.loginUser("kyl_1", "wrong");
        assertTrue(result.contains("incorrect"));
        assertFalse(login.isLoggedIn());
    }

    // === PART 2: MESSAGE TESTS ===
    @Test
    void testMessageLengthSuccess() {
        message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight");
        assertEquals("Message ready to send.", message.checkMessageLength());
    }

    @Test
    void testMessageLengthFailure() {
        String longMsg = "A".repeat(251);
        message = new Message("+27718693002", longMsg);
        String result = message.checkMessageLength();
        assertTrue(result.contains("exceeds 250 characters"));
    }

    @Test
    void testRecipientCellCorrectlyFormatted() {
        message = new Message("+27718693002", "Test");
        assertEquals("Cell phone number successfully captured.", message.checkRecipientCell());
    }

    @Test
    void testRecipientCellIncorrectlyFormatted() {
        message = new Message("08575975889", "Test");
        assertTrue(message.checkRecipientCell().contains("incorrectly formatted"));
    }

    @Test
    void testCreateMessageHash() {
        message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight");
        String hash = message.createMessageHash();
        assertTrue(hash.matches("\\d{2}:0:HITONIGHT"));
    }

    @Test
    void testSendMessageStatus() {
        message = new Message("+27718693002", "Test message");
        message.sendMessage();
        assertEquals("Sent", message.getStatus());
    }

    @Test
    void testStoreMessageStatus() {
        message = new Message("+27718693002", "Test message");
        message.storeMessage();
        assertEquals("Stored", message.getStatus());
    }

    @Test
    void testDisregardMessageStatus() {
        message = new Message("+27718693002", "Test message");
        message.disregardMessage();
        assertEquals("Disregarded", message.getStatus());
    }

    @Test
    void testMessageIDGeneration() {
        message = new Message("+27718693002", "Test");
        assertEquals(10, message.getMessageID().length());
        assertTrue(message.getMessageID().matches("\\d{10}"));
    }
    // === PART 3: POE TESTS ===
    private QuickChat chat;


    // Test 1: SentMessages array has message 1 + 4
    @Test
    void testSentMessagesCorrect() {
        ArrayList<String> expected = new ArrayList<>();
        expected.add("Did you get the cake?");
        expected.add("It is dinner time!");

        ArrayList<String> actual = new ArrayList<>();
        for (String msg : chat.getSentMessages()) {
            if (!msg.isEmpty()) actual.add(msg);
        }
        assertEquals(expected, actual);
    }

    // Test 2: Longest message
    @Test
    void testFindLongestStoredMessage() {
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, chat.findLongestStoredMessage());
    }

    // Test 3: Search ID returns correct message
    @Test
    void testSearchByMessageID() {
        String idToFind = chat.getMessageIDs().get(3); // ID for "It is dinner time!"
        String result = chat.searchByMessageID(idToFind);
        assertTrue(result.contains("0838884567"));
        assertTrue(result.contains("It is dinner time!"));
    }

    // Test 4: Search recipient returns messages 2 + 5
    @Test
    void testSearchByRecipient() {
        ArrayList<String> expected = new ArrayList<>();
        expected.add("Where are you? You are late! I have asked you to be on time.");
        expected.add("Ok, I am leaving without you.");

        ArrayList<String> actual = new ArrayList<>();
        for (int i = 0; i < chat.getRecipients().size(); i++) {
            if (chat.getRecipients().get(i).equals("+27838884567") &&!chat.getStoredMessages().get(i).isEmpty()) {
                actual.add(chat.getStoredMessages().get(i));
            }
        }
        assertEquals(expected, actual);
    }

    // Test 5: Delete message 2 by hash
    @Test
    void testDeleteByMessageHash() {
        String hashToDelete = chat.getMessageHashes().get(1); // Hash for message 2
        int sizeBefore = chat.getStoredMessages().size();

        String result = chat.deleteByMessageHash(hashToDelete);

        int countAfter = 0;
        for (String msg : chat.getStoredMessages()) {
            if (!msg.isEmpty()) countAfter++;
        }

        assertTrue(result.contains("successfully deleted"));
        assertEquals(1, countAfter); // Was 2, now 1
    }
}