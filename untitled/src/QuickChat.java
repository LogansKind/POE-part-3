import java.util.*;

public class QuickChat {
    // 5 PARALLEL ARRAYS
    private final ArrayList<String> sentMessages = new ArrayList<>();
    private final ArrayList<String> disregardedMessages = new ArrayList<>();
    private final ArrayList<String> storedMessages = new ArrayList<>();
    private final ArrayList<String> messageHashes = new ArrayList<>();
    private final ArrayList<String> messageIDs = new ArrayList<>();
    private final ArrayList<String> recipients = new ArrayList<>();

    // Counter for MessageID
    private int messageCount = 0;

    public QuickChat() {
    }

    // PART 2 METHODS REBUILT FOR ARRAYS
    public void sendMessage() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter recipient: ");
        String recipient = sc.nextLine();
        System.out.print("Enter message: ");
        String message = sc.nextLine();

        String id = generateMessageID();
        String hash = createMessageHash(id, message);


        messageIDs.add(id);
        messageHashes.add(hash);
        recipients.add(recipient);
        sentMessages.add(message); // Add to sent array
        storedMessages.add(""); // Placeholder to keep indices aligned
        disregardedMessages.add(""); // Placeholder

        System.out.println("Message sent. ID: " + id);
    }

    public void showRecentMessages() {
        System.out.println("\n--- Sent Messages ---");
        for (String msg : sentMessages) {
            if (!msg.isEmpty()) System.out.println(msg);
        }
    }

    private String generateMessageID() {
        messageCount++;
        return String.format("%010d", messageCount);
    }

    private String createMessageHash(String id, String message) {
        String[] words = message.split(" ");
        String first = words[0];
        String last = words[words.length - 1];
        return id.substring(0, 2) + ":" + messageCount + ":" + first + last;
    }

    // === PART 3 MENU ===
    public void displayMenu() {
        Scanner sc = new Scanner(System.in);
        populateTestData(); // Load test data on startup for POE

        while (true) {
            System.out.println("\n1) Send Message");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.println("4) Stored Messages");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    sendMessage();
                    break;
                case 2:
                    showRecentMessages();
                    break;
                case 3:
                    System.exit(0);
                    break;
                case 4:
                    System.out.println("\na) Display sender + recipient");
                    System.out.println("b) Display longest message");
                    System.out.println("c) Search by Message ID");
                    System.out.println("d) Search by recipient");
                    System.out.println("e) Delete by hash");
                    System.out.println("f) Display report");
                    System.out.print("Choose: ");
                    String sub = sc.nextLine();

                    switch (sub) {
                        case "a": displaySendersAndRecipients(); break;
                        case "b": System.out.println(findLongestStoredMessage()); break;
                        case "c":
                            System.out.print("Enter Message ID: ");
                            System.out.println(searchByMessageID(sc.nextLine()));
                            break;
                        case "d":
                            System.out.print("Enter recipient number: ");
                            searchByRecipient(sc.nextLine());
                            break;
                        case "e":
                            System.out.print("Enter message hash: ");
                            System.out.println(deleteByMessageHash(sc.nextLine()));
                            break;
                        case "f": displayStoredReport(); break;
                    }
                    break;
            }
        }
    }

    // PART 3: STORED MESSAGES FEATURES USING ARRAYS


    public void displaySendersAndRecipients() {
        boolean found = false;
        System.out.println("\n--- Stored Messages: Senders & Recipients ---");
        for (int i = 0; i < storedMessages.size(); i++) {
            if (!storedMessages.get(i).isEmpty()) {
                System.out.println("Sender: Developer | Recipient: " + recipients.get(i));
                found = true;
            }
        }
        if (!found) System.out.println("No stored messages found.");
    }

    //  Find longest stored message
    public String findLongestStoredMessage() {
        String longest = "";
        for (String msg : storedMessages) {
            if (!msg.isEmpty() && msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest.isEmpty()? "No stored messages found." : longest;
    }

    //Search by MessageID
    public String searchByMessageID(String id) {
        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id) &&!storedMessages.get(i).isEmpty()) {
                return "Recipient: " + recipients.get(i) + " | Message: " + storedMessages.get(i);
            }
        }
        return "Message ID not found in stored messages.";
    }

    //Search by recipient
    public void searchByRecipient(String recipient) {
        boolean found = false;
        System.out.println("\n--- Messages for " + recipient + " ---");
        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equals(recipient) &&!storedMessages.get(i).isEmpty()) {
                System.out.println(storedMessages.get(i));
                found = true;
            }
        }
        if (!found) System.out.println("No stored messages found for recipient: " + recipient);
    }

    // Delete by hash
    public String deleteByMessageHash(String hash) {
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash) &&!storedMessages.get(i).isEmpty()) {
                String deletedMsg = storedMessages.get(i);

                // Delete from ALL arrays to keep them aligned
                messageIDs.remove(i);
                messageHashes.remove(i);
                recipients.remove(i);
                sentMessages.remove(i);
                storedMessages.remove(i);
                disregardedMessages.remove(i);

                return "Message: \"" + deletedMsg + "\" successfully deleted.";
            }
        }
        return "Message hash not found in stored messages.";
    }

    //  Display full report
    public void displayStoredReport() {
        boolean found = false;
        System.out.println("\n--- STORED MESSAGES REPORT ---");
        for (int i = 0; i < storedMessages.size(); i++) {
            if (!storedMessages.get(i).isEmpty()) {
                System.out.println("Hash: " + messageHashes.get(i));
                System.out.println("Recipient: " + recipients.get(i));
                System.out.println("Message: " + storedMessages.get(i));
                System.out.println("-----------------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No stored messages to report.");
    }

    // Loads POE test data into arrays
    public void populateTestData() {
        // Clear all arrays
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();
        recipients.clear();
        messageCount = 0;

        // Message 1 - Sent
        addMessage("+27834557896", "Did you get the cake?", "Sent");

        // Message 2 - Stored
        addMessage("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");

        // Message 3 - Disregarded
        addMessage("+27834484567", "Yohoooo, I am at your gate.", "Disregarded");

        // Message 4 - Sent
        addMessage("0838884567", "It is dinner time!", "Sent");

        // Message 5 - Stored
        addMessage("+27838884567", "Ok, I am leaving without you.", "Stored");
    }

    // Helper to add message to correct arrays
    private void addMessage(String recipient, String message, String status) {
        messageCount++;
        String id = String.format("%010d", messageCount);
        String hash = id.substring(0, 2) + ":" + messageCount + ":" + message.split(" ")[0] + message.split(" ")[message.split(" ").length - 1];

        messageIDs.add(id);
        messageHashes.add(hash);
        recipients.add(recipient);

        if (status.equals("Sent")) {
            sentMessages.add(message);
            storedMessages.add("");
            disregardedMessages.add("");
        } else if (status.equals("Stored")) {
            sentMessages.add("");
            storedMessages.add(message);
            disregardedMessages.add("");
        } else if (status.equals("Disregarded")) {
            sentMessages.add("");
            storedMessages.add("");
            disregardedMessages.add(message);
        }
    }

    public ArrayList<String> getSentMessages() { return sentMessages; }
    public ArrayList<String> getStoredMessages() { return storedMessages; }
    public ArrayList<String> getMessageHashes() { return messageHashes; }
    public ArrayList<String> getMessageIDs() { return messageIDs; }
    public ArrayList<String> getRecipients() { return recipients; }
}