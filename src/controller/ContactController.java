package controller;

import dao.ContactDAO;
import model.Contact;

public class ContactController {

    ContactDAO dao = new ContactDAO();

    public void addContact(String name, String phone) {

        Contact c = new Contact(name, phone);

        dao.addContact(c);
    }

    public void searchContact(String name) {
        dao.searchContact(name);
    }

    public void deleteContact(String name) {
        dao.deleteContact(name);
    }

    public void updateNumber(String name, String phone) {
        dao.updateNumber(name, phone);
    }
}