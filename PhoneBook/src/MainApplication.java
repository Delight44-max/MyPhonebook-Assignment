import java.util.Scanner;

public class MainApplication {
    private static final Scanner input = new Scanner(System.in);
    private static final PhoneBooks allPhoneBooks = new PhoneBooks();

    private static void printMainMenu() {
        System.out.println("\n====== Main Menu ======");
        System.out.println("1. Create new PhoneBook");
        System.out.println("2. Add Contact to a PhoneBook");
        System.out.println("3. Search for a Contact");
        System.out.println("4. Delete a Contact from a PhoneBook");
        System.out.println("5. View all contacts in a PhoneBook");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        System.out.println("\n========== Welcome to Delight's PhoneBook Application! ==========");
        boolean running = true;

        while (running) {
            printMainMenu();

            String userInput = input.nextLine();
            int choice = -1;


            if (userInput.matches("\\d+")) {
                choice = Integer.parseInt(userInput);
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice. Please select a valid option.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter phonebook name: ");
                String ownerName = input.nextLine();
                PhoneBook phoneBook = new PhoneBook(ownerName);
                allPhoneBooks.addPhoneBook(phoneBook);
                System.out.println("PhoneBook created for " + ownerName + " successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter phonebook owner name: ");
                String ownerName = input.nextLine();
                PhoneBook book = allPhoneBooks.findPhoneBookByOwnerName(ownerName);

                if (book == null) {
                    System.out.println("PhoneBook not found!");
                } else {
                    System.out.print("Enter contact name: ");
                    String name = input.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = input.nextLine();
                    System.out.print("Enter email: ");
                    String email = input.nextLine();

                    Contact contact = new Contact(name, phone, email);
                    book.addContact(contact);
                    System.out.println("Contact added successfully to " + ownerName + "'s PhoneBook!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter phonebook owner name: ");
                String ownerName = input.nextLine();
                PhoneBook book = allPhoneBooks.findPhoneBookByOwnerName(ownerName);

                if (book == null) {
                    System.out.println("PhoneBook not found!");
                } else {
                    System.out.print("Enter contact name to search: ");
                    String name = input.nextLine();
                    Contact found = book.searchContact(name);

                    if (found != null) {
                        System.out.println("Contact found: " + found.getName() + " | " +
                                found.getPhoneNumber() + " | " + found.getEmail());
                    } else {
                        System.out.println("Contact not found!");
                    }
                }
            }

            else if (choice == 4) {
                System.out.print("Enter phonebook owner name: ");
                String ownerName = input.nextLine();
                PhoneBook book = allPhoneBooks.findPhoneBookByOwnerName(ownerName);

                if (book == null) {
                    System.out.println("PhoneBook not found!");
                } else {
                    System.out.print("Enter contact name to delete: ");
                    String name = input.nextLine();
                    boolean removed = book.removeContact(name);

                    if (removed) {
                        System.out.println("Contact deleted successfully.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                }
            }

            else if (choice == 5) {
                System.out.print("Enter phonebook owner name: ");
                String ownerName = input.nextLine();
                PhoneBook book = allPhoneBooks.findPhoneBookByOwnerName(ownerName);

                if (book == null) {
                    System.out.println("PhoneBook not found!");
                } else {
                    System.out.println("Contacts in " + ownerName + "'s PhoneBook:");
                    book.listContacts();
                }
            }

            else if (choice == 6) {
                System.out.println("Exiting..... Goodbye!");
                running = false;
            }

            if (running && choice != 6) {
                System.out.print("\nReturn to Main Menu? (yes/no): ");
                String again = input.nextLine();
                if (!again.equalsIgnoreCase("yes")) {
                    running = false;
                    System.out.println("Exiting..... Goodbye!");
                }
            }
        }
    }
}
