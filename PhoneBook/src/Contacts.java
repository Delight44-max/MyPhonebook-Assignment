import java.util.ArrayList;
import java.util.List;

public class Contacts {
    private List<Contact> contactList;

    public Contacts() {
        contactList = new ArrayList<>();
    }


    public boolean addContact(Contact contactDetails) {
        if (contactDetails != null) {
            return contactList.add(contactDetails);
        }
        return false;
    }


    public List<Contact> getContacts() {
        return contactList;
    }


    public boolean removeContacts(String name) {
        if (name == null || contactList.isEmpty()) {
            return false;
        }

        for (Contact contact : contactList) {
            if (contact != null && name.equalsIgnoreCase(contact.getName())) {
                contactList.remove(contact);
                return true;
            }
        }
        return false;
    }


    public Contact searchContactByName(String name) {
        if (name == null || contactList.isEmpty()) {
            return null;
        }

        for (Contact contact : contactList) {
            if (contact != null && name.equalsIgnoreCase(contact.getName())) {
                return contact;
            }
        }
        return null;
    }


    public boolean deleteContacts(String name) {
        return removeContacts(name);
    }
}
