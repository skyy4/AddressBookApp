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

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public Optional<Contact> getContactById(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        return contactRepository.findById(id);
    }

    public Contact addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        return contactRepository.save(contact);
    }

    public Optional<Contact> updateContact(Integer id, Contact contact) {
        if (id == null || contact == null) {
            return Optional.empty();
        }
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

    public boolean deleteContact(Integer id) {
        if (id == null) {
            return false;
        }
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
