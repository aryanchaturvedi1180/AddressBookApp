package com.addressbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.addressbook.dto.ContactDTO;
import com.addressbook.entities.Contact;
import com.addressbook.interfaces.IContactService;

@RestController
@RequestMapping("/contacts")
public class AddressBookController {

	@Autowired
	IContactService service;

	@PostMapping
	public Contact createContact(@RequestBody ContactDTO dto) {
		return service.createContact(dto);
	}

	@GetMapping
	public List<Contact> getAllContacts() {
		return service.getAllContacts();
	}

	@PutMapping("/{id}")
	public Contact updateContact(@PathVariable Long id, @RequestBody ContactDTO dto) {

		return service.updateContact(id, dto);
	}

	@DeleteMapping("/{id}")
	public String deleteContact(@PathVariable Long id) {

		service.deleteContact(id);
		return "Deleted Successfully";
	}
}