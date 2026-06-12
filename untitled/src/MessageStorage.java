import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class MessageStorage {

    public static void saveMessagesToJson(List<Message> messages, String filename) {
        try (FileWriter file = new FileWriter(filename)) {
            file.write("[\n");
            for (int i = 0; i < messages.size(); i++) {
                Message msg = messages.get(i);
                file.write("  {\n");
                file.write("    \"messageID\": \"" + escapeJson(msg.getMessageID()) + "\",\n");
                file.write("    \"messageHash\": \"" + escapeJson(msg.getMessageHash()) + "\",\n");
                file.write("    \"recipient\": \"" + escapeJson(msg.getRecipient()) + "\",\n");
                file.write("    \"message\": \"" + escapeJson(msg.getMessageText()) + "\",\n");
                file.write("    \"status\": \"" + escapeJson(msg.getStatus()) + "\"\n");
                file.write("  }");
                if (i < messages.size() - 1) file.write(",");
                file.write("\n");
            }
            file.write("]\n");
            System.out.println("Messages successfully saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }

    private static String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}