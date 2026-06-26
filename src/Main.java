import MODEL.Contact;
import SERVICE.ContactManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Contact contact = new Contact();
        ContactManager contactManager = new ContactManager();

        int choice=0;
        while(choice!=6){
            System.out.println("Welcome to Contact Management System");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter Contact id");
                    int id = input.nextInt();
                    System.out.println("Enter Contact first name");
                    String firstname = input.next();
                    input.nextLine();
                    System.out.println("Enter Contact last name");
                    String lastname = input.next();
                    System.out.println("Enter Contact email");
                    String email = input.next();
                    System.out.println("Enter Contact address");
                    String address = input.next();
                    System.out.println("Enter Contact phone number");
                    String phonenumber = input.next();
                    contact.setId(id);
                    contact.setFirstName(firstname);
                    contact.setLastName(lastname);
                    contact.setEmail(email);
                    contact.setAddress(address);
                    contact.setPhonenumber(phonenumber);
                    contactManager.addContact(contact);
                    break;
                case 2:
                    contactManager.ViewContacts();
                    break;
                case 3:
                    System.out.println("Enter Contact id to search:");
                    int contactId = input.nextInt();
                    contact.setId(contactId);
                    contactManager.searchContact(contactId);
                    break;
                case 4:
                    System.out.println("Enter Contact id to update contact:");
                    int id1 = input.nextInt();
                    System.out.println("Enter Contact new first name");
                    String newFirstname = input.next();
                    System.out.println("Enter Contact new last name");
                    String newLastname = input.next();
                    System.out.println("Enter Contact new email");
                    String newEmail = input.next();
                    System.out.println("Enter Contact new address");
                    String newAddress = input.next();
                    System.out.println("Enter Contact new phone number");
                    String newPhonenumber = input.next();
                    contact.setId(id1);
                    contact.setFirstName(newFirstname);
                    contact.setLastName(newLastname);
                    contact.setEmail(newEmail);
                    contact.setAddress(newAddress);
                    contact.setPhonenumber(newPhonenumber);
                    contactManager.UpdateContact(id1,newFirstname,newLastname,newEmail,newAddress,newPhonenumber);
                    break;
                case 5:
                    System.out.println("Enter Contact id to delete contact:");
                    int id2 = input.nextInt();
                    contact.setId(id2);
                    contactManager.deleteContact(id2);
                    break;
                default:
                    System.out.println("Invalid choice");



            }
        }
    }
}