import java.util.ArrayList;

public class Contact {
    private String name;
    private String phoneNumber;
    private String email;
    private ArrayList<Contact> contacts;


    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }



    public Contact() {
        contacts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }


    public int isProfessionalEmail() {
        int count = 0;
       if (this.email.endsWith("@work.com")) {
           count++;
       }
       else {
           System.out.println("No professional emails.");
        }
       return count;
    }


    public void displayContactInfo() {
        int count = 1;
        for (Contact contact : contacts) {
            System.out.println("Contact " +  count + ": ");
            System.out.println(contact);
            System.out.println();
            count++;
        }

    }
}
