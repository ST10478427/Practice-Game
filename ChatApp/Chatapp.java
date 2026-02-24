package ChatApp;

import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Chatapp {
    static List<Message> messageList = new ArrayList<>();

    public static void main(String[] args) {
        // Create a new account object to store user details
        Account acc1 = new Account();
        String tempname;
        String temppass;
        String tempnum;
        boolean namecheck = false;
        boolean passcheck = false;
        boolean numcheck = false;
        int menuactive;
        int remainingmessage = 0;
        long hashcode = 0;
        int totalsent = 0;
        String recipientnum = "";
        String usermessage = "";
        String messagehash = "";

        // Prompt user for username and validate
        tempname = JOptionPane.showInputDialog("Enter first name:");
        while (!namecheck) {
            if (checkusername(tempname)) {
                JOptionPane.showMessageDialog(null, "Username successfully captured");
                namecheck = true;
            } else {
                tempname = JOptionPane.showInputDialog("Username not correct, please check that it contains an underscore and is no longer than 5 characters:");
            }
        }

        // Prompt user for password and validate
        temppass = JOptionPane.showInputDialog("Enter password:");
        while (!passcheck) {
            if (checkpassword(temppass)) {
                JOptionPane.showMessageDialog(null, "Password successfully captured");
                passcheck = true;
            } else {
                temppass = JOptionPane.showInputDialog("Password not correct, please check that it is at least 8 characters long, contains at least one uppercase letter, one number, and one special character:");
            }
        }

        // Prompt user for number and validate
        tempnum = JOptionPane.showInputDialog("Enter account number:");
        while (!numcheck) {
            if (checknumber(tempnum)) {
                JOptionPane.showMessageDialog(null, "Number successfully captured");
                numcheck = true;
                menuactive = 0;
            } else {
                tempnum = JOptionPane.showInputDialog("Number not correct, please check that it is 10 digits long:");
            }
        }

        // Save details to account object and display them
        acc1.details(tempname, temppass, tempnum);
        acc1.display();

        // Login attempt process
        Login loginSystem = new Login();
        loginSystem.attemptLogin(acc1);

        // Main program loop
        boolean programup = true;
        while (programup) {
            int userchoice = 0;
            boolean run = true;

            // Show initial menu and handle selection
            while (run) {
                userchoice = optionselect();

                if (userchoice == 1) {
                    remainingmessage = sendmessage();  // Ask user how many messages to send
                    run = false;
                } else if (userchoice == 2) {
                    JOptionPane.showMessageDialog(null, "Coming soon!");  // Placeholder for future feature
                } else if (userchoice == 3) {
                    System.exit(0);  // Exit the program
                } else if (userchoice == 4) {
                    finalToolsMenu();  // Show tools menu
                }
            }

            // Send the specified number of messages
            while (remainingmessage > 0) {
                hashcode = randomten();  // Generate random hash
                usermessage = message();  // Get user message
                recipientnum = recipient();  // Get recipient number
                messagehash = Integer.toString(remainingmessage) + ":" + first2(hashcode) + ":" + firstlastupper(usermessage);  // Create hash string
                remainingmessage--;
                totalsent++;
                messageList.add(new Message(hashcode, messagehash, usermessage, recipientnum));  // Add message to list
            }

            // Menu to choose what to do with message
            userchoice = optionselect2();
            if (userchoice == 1) {
                JOptionPane.showMessageDialog(null, hashcode + recipientnum + messagehash + usermessage);
            } else if (userchoice == 2) {
                JOptionPane.showMessageDialog(null, "Message disregarded");
            } else if (userchoice == 3) {
                writetojson(messagehash, usermessage, hashcode, "message no." + totalsent);  // Save message to file
            }

            JOptionPane.showMessageDialog(null, "You have sent " + totalsent + " messages");
        }
    }

    // Displays various tools and report options for messages
    public static void finalToolsMenu() {
        String[] options = {
            "Display all senders and recipients",
            "Display the longest message",
            "Search message by ID",
            "Delete message by hash",
            "Display full report"
        };

        int choice = JOptionPane.showOptionDialog(
            null,
            "Select a message report option:",
            "Message Tools",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        switch (choice) {
            case 0 -> {
                StringBuilder sb = new StringBuilder();
                for (Message msg : messageList) {
                    sb.append("Sender: You, Recipient: ").append(msg.recipient).append("\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
            case 1 -> {
                Message longest = null;
                for (Message msg : messageList) {
                    if (longest == null || msg.message.length() > longest.message.length()) {
                        longest = msg;
                    }
                }
                if (longest != null) {
                    JOptionPane.showMessageDialog(null, "Longest Message: " + longest.message);
                }
            }
            case 2 -> {
                String id = JOptionPane.showInputDialog("Enter Message Hash:");
                for (Message msg : messageList) {
                    if (msg.hashCodeStr.equals(id)) {
                        JOptionPane.showMessageDialog(null, "Recipient: " + msg.recipient + "\nMessage: " + msg.message);
                        return;
                    }
                }
                JOptionPane.showMessageDialog(null, "Message not found.");
            }
            case 3 -> {
                String hashStr = JOptionPane.showInputDialog("Enter Message Hash to delete:");
                Iterator<Message> iterator = messageList.iterator();
                while (iterator.hasNext()) {
                    if (iterator.next().hashCodeStr.equals(hashStr)) {
                        iterator.remove();
                        JOptionPane.showMessageDialog(null, "Message deleted.");
                        return;
                    }
                }
                JOptionPane.showMessageDialog(null, "Message not found.");
            }
            case 4 -> {
                StringBuilder report = new StringBuilder();
                for (Message msg : messageList) {
                    report.append("Hash: ").append(msg.hashCode)
                          .append(", HashID: ").append(msg.hashCodeStr)
                          .append(", Recipient: ").append(msg.recipient)
                          .append(", Message: ").append(msg.message).append("\n");
                }
                JOptionPane.showMessageDialog(null, report.toString());
            }
        }
    }

    // Represents a single message object
    public static class Message {
        long hashCode;
        String hashCodeStr;
        String message;
        String recipient;

        Message(long hashCode, String hashCodeStr, String message, String recipient) {
            this.hashCode = hashCode;
            this.hashCodeStr = hashCodeStr;
            this.message = message;
            this.recipient = recipient;
        }
    }

    // Returns the first 2 digits of a long number
    public static String first2(long number) {
        String numStr = Long.toString(Math.abs(number));
        return numStr.length() < 2 ? numStr : numStr.substring(0, 2);
    }

    // Returns first and last words of a message in uppercase
    public static String firstlastupper(String input) {
        String[] words = input.trim().split("\\s+");
        if (words.length == 0) return "";
        if (words.length == 1) return words[0].toUpperCase();
        return words[0].toUpperCase() + " " + words[words.length - 1].toUpperCase();
    }

    // Writes a message to a JSON-style file
    public static void writetojson(String str1, String str2, long longNumber, String filename) {
        String json = String.format("{\n  \"string1\": \"%s\",\n  \"string2\": \"%s\",\n  \"longValue\": %d\n}",
                escape(str1), escape(str2), longNumber);
        try (FileWriter file = new FileWriter(filename)) {
            file.write(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Escapes special characters in strings for JSON format
    private static String escape(String str) {
        return str.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    // Prompt and validate recipient phone number
    public static String recipient() {
        while (true) {
            String temp = JOptionPane.showInputDialog("Enter recipient number:");
            if (checknumber(temp)) return temp;
        }
    }

    // Generates a random 10-digit number
    public static long randomten() {
        return 1_000_000_000L + (long) (new Random().nextDouble() * 9_000_000_000L);
    }

    // Checks if username contains "_" and is less than 6 characters
    public static boolean checkusername(String username) {
        return username.contains("_") && username.length() < 6;
    }

    // Validates password with required criteria
    public static boolean checkpassword(String password) {
        return password.length() >= 8 &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*\\d.*") &&
                password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
    }

    // Validates phone number format
    public static boolean checknumber(String number) {
        return number.matches("0\\d{9}") || number.matches("\\+27\\d{9}");
    }

    // Account class to store user details
    public static class Account {
        String name, password, number;
        public void details(String name, String password, String number) {
            this.name = name;
            this.password = password;
            this.number = number;
        }
        public void display() {
            System.out.println("name: " + name);
            System.out.println("password: " + password);
            System.out.println("number: " + number);
        }
    }

    // Handles login attempts
    public static class Login {
        public void attemptLogin(Account acc) {
            JOptionPane.showMessageDialog(null, "Please log in with your details.");
            boolean loggedIn = false;
            while (!loggedIn) {
                String loginName = JOptionPane.showInputDialog("Enter your username:");
                String loginPass = JOptionPane.showInputDialog("Enter your password:");
                if (acc.name.equals(loginName) && acc.password.equals(loginPass)) {
                    JOptionPane.showMessageDialog(null, "Login successful. Welcome, " + acc.name + "!");
                    loggedIn = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed. Incorrect details. Please try again.");
                }
            }
        }
    }

    // Menu after sending message
    public static int optionselect2() {
        String[] options = {"Send message", "Disregard message", "Store message for later"};
        int choice = JOptionPane.showOptionDialog(null, "Please select an option:", "Option Selection",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        return choice + 1;
    }

    // Main options menu
    public static int optionselect() {
        String[] options = {"Send message", "Show recently sent messages", "Quit", "View message tools menu"};
        int choice = JOptionPane.showOptionDialog(null, "Please select an option:", "Option Selection",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        return choice + 1;
    }

    // Ask user how many messages they want to send
    public static int sendmessage() {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(null, "How many messages do you want to send:");
                int number = Integer.parseInt(input);
                JOptionPane.showMessageDialog(null, "You entered: " + number);
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid integer.");
            }
        }
    }

    // Prompt user to enter a message and validate length
    public static String message() {
        while (true) {
            String input = JOptionPane.showInputDialog(null, "Enter your message (max 250 characters):");
            if (input == null) System.exit(0);
            if (input.length() <= 250) {
                JOptionPane.showMessageDialog(null, "You entered:\n" + input);
                return input;
            } else {
                JOptionPane.showMessageDialog(null, "Input is too long. Please enter 250 characters or fewer.");
            }
        }
    }
}