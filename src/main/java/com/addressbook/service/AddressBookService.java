package com.addressbook.service;

import com.addressbook.model.Contact;
import com.addressbook.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AddressBookService {

    @Autowired
    private ContactRepository contactRepository;

    /**
     * Get all contacts from the database
     * @return List of all contacts
     */
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    /**
     * Get a single contact by ID
     * @param id Contact ID
     * @return Optional containing the contact if found
     */
    public Optional<Contact> getContactById(Integer id) {
        return contactRepository.findById(id);
    }

    /**
     * Add a new contact
     * @param contact Contact object to add
     * @return Saved contact
     */
    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);
    }

    /**
     * Update an existing contact
     * @param id Contact ID
     * @param contact Updated contact object
     * @return Updated contact or empty Optional if not found
     */
    public Optional<Contact> updateContact(Integer id, Contact contact) {
        Optional<Contact> existingContact = contactRepository.findById(id);
        if (existingContact.isPresent()) {
            Contact contactToUpdate = existingContact.get();
            if (contact.getFirstName() != null) {
                contactToUpdate.setFirstName(contact.getFirstName());
            }
            if (contact.getLastName() != null) {
                contactToUpdate.setLastName(contact.getLastName());
            }
            if (contact.getAddress() != null) {
                contactToUpdate.setAddress(contact.getAddress());
            }
            if (contact.getCity() != null) {
                contactToUpdate.setCity(contact.getCity());
            }
            if (contact.getState() != null) {
                contactToUpdate.setState(contact.getState());
            }
            if (contact.getZip() != null) {
                contactToUpdate.setZip(contact.getZip());
            }
            if (contact.getPhoneNumber() != null) {
                contactToUpdate.setPhoneNumber(contact.getPhoneNumber());
            }
            if (contact.getEmail() != null) {
                contactToUpdate.setEmail(contact.getEmail());
            }
            return Optional.of(contactRepository.save(contactToUpdate));
        }
        return Optional.empty();
    }

    /**
     * Delete a contact by ID
     * @param id Contact ID
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteContact(Integer id) {
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
