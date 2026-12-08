import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_setsNameCorrectly() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        Contact c = new Contact("Grace Hopper", "555-0000");
        assertEquals("Grace Hopper", c.getName());
    }

    @Test
    void toString_containsName() {
        Contact c = new Contact("Alan Turing", "555-0001");
        assertTrue(c.toString().contains("Alan Turing"));
    }

    @Test
    void toString_containsPhone() {
        Contact c = new Contact("Alan Turing", "555-0001");
        assertTrue(c.toString().contains("555-0001"));
    }

    // Additional test: creating another contact does not change the first
    @Test
    void creatingAnotherContactDoesNotChangeExistingContact() {
        Contact another = new Contact("Grace Hopper", "+1 212 555 0102");

        assertEquals("Ada Lovelace", contact.getName());
        assertEquals("+1 617 555 0101", contact.getPhone());
        assertEquals("Grace Hopper", another.getName());
    }

    @Test
    void contactsWithSameNameMaintainIndependentPhoneNumbers() {
        Contact first = new Contact("Ada Lovelace", "111-1111");
        Contact second = new Contact("Ada Lovelace", "222-2222");

        assertEquals("111-1111", first.getPhone());
        assertEquals("222-2222", second.getPhone());
        assertEquals("Ada Lovelace", first.getName());
        assertEquals("Ada Lovelace", second.getName());
    }
}
