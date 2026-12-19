package contacts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Checks that the service manages contacts by ID and validates updates. */
class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        // Start each test with an empty service and a sample contact.
        service = new ContactService();
        contact = new Contact("C1", "Ana", "Rivera", "2525550123", "12 Main St");
    }

    @Test
    void addsContactsWithDifferentIds() {
        Contact second = new Contact("C2", "Luis", "Torres", "2525550124", "13 Main St");
        service.addContact(contact);
        service.addContact(second);

        assertSame(contact, service.getContact("C1"));
        assertSame(second, service.getContact("C2"));
    }

    @Test
    void rejectsDuplicateIdAndKeepsOriginal() {
        service.addContact(contact);
        Contact duplicate = new Contact("C1", "Luis", "Torres", "2525550124", "13 Main St");

        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        // A rejected duplicate must leave the original contact stored under this ID.
        assertSame(contact, service.getContact("C1"));
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesOnlyTheContactWithTheSpecifiedId() {
        Contact second = new Contact("C2", "Luis", "Torres", "2525550124", "13 Main St");
        service.addContact(contact);
        service.addContact(second);

        service.deleteContact("C1");

        assertThrows(IllegalArgumentException.class, () -> service.getContact("C1"));
        assertSame(second, service.getContact("C2"));
    }

    @Test
    void updatesAllEditableFieldsForTheSpecifiedId() {
        Contact second = new Contact("C2", "Luis", "Torres", "2525550124", "13 Main St");
        service.addContact(contact);
        service.addContact(second);

        service.updateFirstName("C1", "Elena");
        service.updateLastName("C1", "Santos");
        service.updatePhone("C1", "0123456789");
        service.updateAddress("C1", "25 Oak Ave");

        Contact updated = service.getContact("C1");
        // The editable fields can change while the original ID still identifies the contact.
        assertEquals("C1", updated.getContactId());
        assertEquals("Elena", updated.getFirstName());
        assertEquals("Santos", updated.getLastName());
        assertEquals("0123456789", updated.getPhone());
        assertEquals("25 Oak Ave", updated.getAddress());
        assertEquals("Luis", service.getContact("C2").getFirstName());
    }

    @Test
    void rejectsInvalidUpdatesAndKeepsExistingValues() {
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C1", null));
        assertThrows(IllegalArgumentException.class,
                     () -> service.updateLastName("C1", "12345678901"));
        assertThrows(IllegalArgumentException.class,
                     () -> service.updatePhone("C1", "252555012X"));
        assertThrows(IllegalArgumentException.class,
                     () -> service.updateAddress("C1", "1234567890123456789012345678901"));

        // Rejected updates must leave the stored field values intact.
        assertEquals("Ana", contact.getFirstName());
        assertEquals("Rivera", contact.getLastName());
        assertEquals("2525550123", contact.getPhone());
        assertEquals("12 Main St", contact.getAddress());
    }

    @Test
    void rejectsDeletingOrUpdatingAnUnknownId() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("C9"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C9", "Ana"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C9", "Rivera"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C9", "2525550123"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("C9", "12 Main St"));
    }
}
