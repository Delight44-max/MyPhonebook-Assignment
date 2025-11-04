import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {

    private PhoneBook myPhoneBook;
    private Contact contactDetails;
    private Contacts myContacts;
    private PhoneBooks myPhoneBooks;

    @BeforeEach
    public void setUp() {
        myPhoneBook = new PhoneBook("Delight");
        contactDetails = new Contact("Delight", "08012345678", "delight@gmail.com");
        myContacts = new Contacts();
        myPhoneBooks = new PhoneBooks();
    }

    @Test
    public void testCanAddContactToPhoneBook() {
        myPhoneBook.addContact(contactDetails);
        assertEquals(1, myPhoneBook.getContacts().size());
        Contact contact = myPhoneBook.getContacts().get(0);
        assertEquals("Delight", contact.getName());
        assertEquals("08012345678", contact.getPhoneNumber());
        assertEquals("delight@gmail.com", contact.getEmail());
    }

    @Test
    public void testCanAddPhoneBookToPhoneBooks() {
        myPhoneBooks.addPhoneBook(myPhoneBook);
        assertEquals(1, myPhoneBooks.getAllPhoneBooks().size());
        assertEquals("Delight", myPhoneBooks.getAllPhoneBooks().get(0).getOwnerName());
    }

    @Test
    public void testCanRemovePhoneBook() {
        myPhoneBooks.addPhoneBook(myPhoneBook);
        boolean removed = myPhoneBooks.removePhoneBookByOwnerName("Delight");
        assertTrue(removed);
        assertEquals(0, myPhoneBooks.getAllPhoneBooks().size());
    }

    @Test
    public void testCanRemoveContactFromContacts() {
        myContacts.addContact(contactDetails);
        boolean removed = myContacts.removeContacts("Delight");
        assertTrue(removed);
        assertEquals(0, myContacts.getContacts().size());
    }

    @Test
    public void testCanFindBooksByOwnerName() {
        myPhoneBooks.addPhoneBook(myPhoneBook);
        PhoneBook foundBook = myPhoneBooks.findPhoneBookByOwnerName("Delight");
        assertNotNull(foundBook);
        assertEquals("Delight", foundBook.getOwnerName());
    }

    @Test
    public void testCanSearchContactByNameInContacts() {
        myContacts.addContact(contactDetails);
        Contact foundContact = myContacts.searchContactByName("Delight");
        assertNotNull(foundContact);
        assertEquals("Delight", foundContact.getName());
        assertEquals("08012345678", foundContact.getPhoneNumber());
        assertEquals("delight@gmail.com", foundContact.getEmail());
    }

    @Test
    public void testDeleteContactFromContacts() {
        myContacts.addContact(contactDetails);
        boolean deleted = myContacts.deleteContacts("Delight");
        assertTrue(deleted);
        assertEquals(0, myContacts.getContacts().size());
    }

    @Test
    public void testCountPhoneBooks() {
        myPhoneBooks.addPhoneBook(myPhoneBook);
        myPhoneBooks.addPhoneBook(new PhoneBook("Jahdebube"));
        myPhoneBooks.addPhoneBook(new PhoneBook("Eboagoro"));
        assertEquals(3, myPhoneBooks.countPhoneBooks());
    }
}
