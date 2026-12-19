package contacts;

import java.util.HashMap;
import java.util.Map;

/**
 * Stores contacts in memory and uses each contact's ID to find it.
 * Updates use the validation rules in {@link Contact}.
 */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    /**
     * Adds a contact with a unique ID.
     *
     * @param contact the contact to add
     * @throws IllegalArgumentException if the contact is null or its ID is already in use
     */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact is required.");
        }
        if (contacts.putIfAbsent(contact.getContactId(), contact) != null) {
            throw new IllegalArgumentException("Contact ID already exists: " + contact.getContactId());
        }
    }

    /**
     * Removes the contact with the given ID.
     *
     * @param contactId the ID of the contact to delete
     * @throws IllegalArgumentException if the ID is unknown
     */
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
    }

    /**
     * Finds the stored contact with the given ID.
     *
     * @param contactId the ID to look up
     * @return the stored contact
     * @throws IllegalArgumentException if the ID is unknown
     */
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        return contact;
    }

    /**
     * Changes the first name of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param firstName the new first name
     * @throws IllegalArgumentException if the ID is unknown or the name is invalid
     */
    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    /**
     * Changes the last name of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param lastName the new last name
     * @throws IllegalArgumentException if the ID is unknown or the name is invalid
     */
    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    /**
     * Changes the phone number of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param phone the new phone number
     * @throws IllegalArgumentException if the ID is unknown or the phone number is invalid
     */
    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    /**
     * Changes the address of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param address the new address
     * @throws IllegalArgumentException if the ID is unknown or the address is invalid
     */
    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }
}
