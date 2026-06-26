package SERVICE;

import MODEL.Contact;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ContactManager {
    List<Contact> contacts=new ArrayList<Contact>();
    public void addContact(Contact contact){
        contacts.add(contact);
        System.out.println("Contact added successfully");
    }
    public void ViewContacts(){
       if (contacts.isEmpty()){
           System.out.println("Nothing to view");
       }
       else {
           for(Contact contact:contacts){
               System.out.println(contact);
           }
       }
    }
    public void searchContact(int id) {
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                System.out.println(contact);
                return;
            }
        }
        System.out.println("Contact not found");

    }
    public void UpdateContact(int id,String newfirstName,String newlastName,String newemail,String newphoneNumber,String newaddress){
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                contact.setFirstName(newfirstName);
                contact.setLastName(newlastName);
                contact.setEmail(newemail);
                contact.setPhonenumber(newphoneNumber);
                contact.setAddress(newaddress);
                System.out.println("Contact updated successfully");
                return;
            }
        }
        System.out.println("Contact not found");
    }
    public void deleteContact(int id){
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()){
            Contact contact = iterator.next();
            if (contact.getId() == id){
                contacts.remove(contact);
                System.out.println("Contact deleted successfully");
                return;
            }
        }
        System.out.println("Contact not found");
    }

}