import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         // Initialize the message service
        MessageService service = new MessageService();

        Scanner input = new Scanner(System.in);

        System.out.println("=== USER REGISTRATION ===");

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter South African cellphone number (+27…): ");
        String cellNumber = input.nextLine();

        // Create Login object
        Login user = new Login(username, password, cellNumber, firstName, lastName);

        // Attempt registration
        String regMessage = user.registerUser();
        System.out.println(regMessage);

        // If registration failed, stop
        if (!regMessage.equals("Registration successful!")) {
            System.out.println("Please restart the program and try again.");
            return;
        }

        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        // Login status message
        String loginStatus = user.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);
 

        // Load test data and populate arrays
        service.populateArrays(TestDataLoader.loadTestData());

        // Display all sent messages with their recipients
        System.out.println("Sent Messages and Recipients:");
        service.displaySenderRecipient().forEach(System.out::println);

        // Display the longest sent message
        System.out.println("\nLongest Sent Message:");
        System.out.println(service.longestSentMessage());

        // Search for a specific message ID (for example, message 4)
        String idToSearch = service.sentMessages.get(1).getId();  // Use the ID of the second message
        System.out.println("\nSearch for Message ID " + idToSearch + ":");
        Message searchedMessage = service.searchByMessageID(idToSearch);
        if (searchedMessage != null) {
            System.out.println("Recipient: " + searchedMessage.getRecipient());
            System.out.println("Message: " + searchedMessage.getMessage());
        } else {
            System.out.println("Message not found.");
        }

        // Search for messages sent to +27838884567
        System.out.println("\nMessages sent to +27838884567:");
        List<String> messages = service.searchByRecipient("+27838884567");
        messages.forEach(System.out::println);

        // Delete a message using its hash (for example, the second message)
        String hashToDelete = service.storedMessages.get(0).getHash();
        System.out.println("\nDeleting message with hash " + hashToDelete + ":");
        System.out.println(service.deleteByHash(hashToDelete));

        // Display report of all sent messages
        System.out.println("\nFull Sent Messages Report:");
        service.displayReport().forEach(System.out::println);
    }
    }
