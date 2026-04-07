package com.addressbook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.addressbook.entities.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>{

}