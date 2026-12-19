package contacts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Checks that the Contact constructor enforces the field requirements. */
class ContactTest {
    @Test
    void acceptsMaximumLengthsAndPhoneWithLeadingZero() {
        // Use the maximum allowed lengths and make sure the leading zero is preserved.
        Contact contact = new Contact("1234567890", "Alexandria", "Montgomery",
                                      "0123456789", "123456789012345678901234567890");

        assertEquals("1234567890", contact.getContactId());
        assertEquals("Alexandria", contact.getFirstName());
        assertEquals("Montgomery", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    // Each parameterized test runs once for null and once per invalid example.
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = "12345678901")
    void rejectsInvalidContactId(String id) {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact(id, "Ana", "Rivera", "2525550123", "12 Main St"));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = "12345678901")
    void rejectsInvalidFirstName(String firstName) {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact("C1", firstName, "Rivera", "2525550123", "12 Main St"));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = "12345678901")
    void rejectsInvalidLastName(String lastName) {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact("C1", "Ana", lastName, "2525550123", "12 Main St"));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"123456789", "12345678901", "252555012X", "252-555-0123"})
    void rejectsInvalidPhone(String phone) {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact("C1", "Ana", "Rivera", phone, "12 Main St"));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = "1234567890123456789012345678901")
    void rejectsInvalidAddress(String address) {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact("C1", "Ana", "Rivera", "2525550123", address));
    }
}
