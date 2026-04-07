package com.addressbook.interfaces;

import java.util.List;

import com.addressbook.dto.ContactDTO;
import com.addressbook.entities.Contact;

public interface IContactService {

    Contact createContact(ContactDTO dto);

    List<Contact> getAllContacts();

    Contact updateContact(Long id, ContactDTO dto);

    void deleteContact(Long id);
}