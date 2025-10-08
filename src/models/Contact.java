package models;

public class Contact {
    private Long idContact;
    private String name;
    private String phoneNumber;

    public Contact(Long idContact, String name, String phoneNumber) {
        this.idContact = idContact;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public Long getIdContact() {
        return idContact;
    }

    public void setIdContact(Long idContact) {
        this.idContact = idContact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "\nContact{" +
                "idContact=" + idContact +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
