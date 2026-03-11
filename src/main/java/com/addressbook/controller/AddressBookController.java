package com.addressbook.controller;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contacts")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * GET /contacts
     * Retrieve all contacts
     */
    @GetMapping
    public ResponseEntity<List<Contact>> getAllContacts() {
        List<Contact> contacts = addressBookService.getAllContacts();
        return ResponseEntity.ok(contacts);
    }

    /**
     * GET /contacts/{id}
     * Retrieve a specific contact by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable Integer id) {
        Optional<Contact> contact = addressBookService.getContactById(id);
        if (contact.isPresent()) {
            return ResponseEntity.ok(contact.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }

    /**
     * POST /contacts
     * Create a new contact
     */
    @PostMapping
    public ResponseEntity<Contact> addContact(@RequestBody Contact contact) {
        Contact savedContact = addressBookService.addContact(contact);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedContact);
    }

    /**
     * PUT /contacts/{id}
     * Update an existing contact
     */
    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(
            @PathVariable Integer id,
            @RequestBody Contact contact) {
        Optional<Contact> updatedContact = addressBookService.updateContact(id, contact);
        if (updatedContact.isPresent()) {
            return ResponseEntity.ok(updatedContact.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }

    /**
     * DELETE /contacts/{id}
     * Delete a contact by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable Integer id) {
        boolean isDeleted = addressBookService.deleteContact(id);
        if (isDeleted) {
            return ResponseEntity.ok("Contact with ID " + id + " has been deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Contact with ID " + id + " not found.");
        }
    }
}
