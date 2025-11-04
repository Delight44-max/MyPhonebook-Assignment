import java.util.ArrayList;
import java.util.List;

public class PhoneBooks {

    private List<PhoneBook> phoneBooks;

    public PhoneBooks() {
        phoneBooks = new ArrayList<>();
    }


    public boolean addPhoneBook(PhoneBook phoneBook) {
        if (phoneBook != null) {
            return phoneBooks.add(phoneBook);
        }
        return false;
    }


    public List<PhoneBook> getAllPhoneBooks() {
        return phoneBooks;
    }


    public boolean removePhoneBookByOwnerName(String ownerName) {
        if (ownerName == null || phoneBooks.isEmpty()) {
            return false;
        }

        PhoneBook bookToRemove = null;
        for (PhoneBook myPhoneBook : phoneBooks) {
            if (myPhoneBook != null && ownerName.equalsIgnoreCase(myPhoneBook.getOwnerName())) {
                bookToRemove = myPhoneBook;
                break;
            }
        }

        if (bookToRemove != null) {
            phoneBooks.remove(bookToRemove);
            return true;
        }
        return false;
    }


    public PhoneBook findPhoneBookByOwnerName(String ownerName) {
        if (ownerName == null || phoneBooks.isEmpty()) {
            return null;
        }

        for (PhoneBook myPhoneBook : phoneBooks) {
            if (myPhoneBook != null && ownerName.equalsIgnoreCase(myPhoneBook.getOwnerName())) {
                return myPhoneBook;
            }
        }
        return null;
    }


    public int countPhoneBooks() {
        return phoneBooks.size();
    }
}
