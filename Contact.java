package contacts;

/** A contact with a fixed ID and editable name, phone, and address fields. */
public final class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Creates a contact and validates each field.
     *
     * @param contactId the contact ID, up to 10 characters
     * @param firstName the first name, up to 10 characters
     * @param lastName the last name, up to 10 characters
     * @param phone exactly 10 digits, stored as text to preserve leading zeros
     * @param address the address, up to 30 characters
     * @throws IllegalArgumentException if a value is null or violates its field rules
     */
    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        validateLength(contactId, 10, "Contact ID");
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    /**
     * Updates the first name.
     *
     * @param firstName the new first name, up to 10 characters
     * @throws IllegalArgumentException if the name is null or too long
     */
    public void setFirstName(String firstName) {
        validateLength(firstName, 10, "First name");
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    /**
     * Updates the last name.
     *
     * @param lastName the new last name, up to 10 characters
     * @throws IllegalArgumentException if the name is null or too long
     */
    public void setLastName(String lastName) {
        validateLength(lastName, 10, "Last name");
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    /**
     * Updates the phone number.
     *
     * @param phone the new phone number as 10 digits
     * @throws IllegalArgumentException if the number is null or fails the digit check
     */
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must be exactly 10 digits.");
        }
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    /**
     * Updates the address.
     *
     * @param address the new address, up to 30 characters
     * @throws IllegalArgumentException if the address is null or too long
     */
    public void setAddress(String address) {
        validateLength(address, 30, "Address");
        this.address = address;
    }

    private static void validateLength(String value, int maxLength, String fieldName) {
        if (value == null || value.length() > maxLength) {
            throw new IllegalArgumentException(
                fieldName + " must be non-null and at most " + maxLength + " characters."
            );
        }
    }
}
