import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneBook {

    private String ownerName;
    private List<Contact> contacts;

    public PhoneBook(String ownerName) {
        this.ownerName = ownerName;
        this.contacts = new ArrayList<>();
    }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }


    public boolean addContact(Contact contact) {
        if (contact != null) {
            contacts.add(contact);
            return true;
        }
        return false;
    }


    public boolean removeContact(String name) {
        if (name == null || contacts.isEmpty()) {
            return false;
        }

        Contact contactToRemove = null;
        for (Contact contact : contacts) {
            if (contact.getName() != null && contact.getName().equalsIgnoreCase(name)) {
                contactToRemove = contact;
                break;
            }
        }

        if (contactToRemove != null) {
            contacts.remove(contactToRemove);
            return true;
        }

        return false;
    }



    public Contact searchContact(String name) {
        if (name == null) return null;
        for (Contact contactName : contacts) {
            if (contactName.getName() != null && contactName.getName().equalsIgnoreCase(name)) {
                return contactName;
            }
        }
        return null;
    }


    public void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts in this phonebook.");
            return;
        }
        for (Contact contactList : contacts) {
            System.out.println("Name: " + contactList.getName() + ", Phone: " + contactList.getPhoneNumber() + ", Email: " + contactList.getEmail());
        }
    }


    public static Contact createContactFromInput(Scanner scanner) {
        System.out.print("Enter contact name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        return new Contact(name, phone, email);
    }


    public List<Contact> getContacts() {
        return contacts;
    }
}
