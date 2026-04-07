package com.addressbook.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.addressbook.dto.ContactDTO;
import com.addressbook.entities.Contact;
import com.addressbook.interfaces.IContactService;
import com.addressbook.repositories.ContactRepository;

@Service
public class ContactService implements IContactService{

    @Autowired
    ContactRepository repository;

    @Override
    public Contact createContact(ContactDTO dto) {

        Contact contact = new Contact();

        contact.setFirstName(dto.firstName);
        contact.setLastName(dto.lastName);
        contact.setAddress(dto.address);
        contact.setCity(dto.city);
        contact.setState(dto.state);
        contact.setZip(dto.zip);
        contact.setPhone(dto.phone);
        contact.setEmail(dto.email);

        return repository.save(contact);
    }

    @Override
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    @Override
    public Contact updateContact(Long id, ContactDTO dto) {

        Contact contact = repository.findById(id).orElse(null);

        if(contact != null){

            contact.setFirstName(dto.firstName);
            contact.setLastName(dto.lastName);
            contact.setAddress(dto.address);
            contact.setCity(dto.city);
            contact.setState(dto.state);
            contact.setZip(dto.zip);
            contact.setPhone(dto.phone);
            contact.setEmail(dto.email);

            return repository.save(contact);
        }

        return null;
    }

    @Override
    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}