package com.campusdual.appmazing.controller;

import com.campusdual.appmazing.api.IContactService;
import com.campusdual.appmazing.model.dto.ContactDTO;
import org.hibernate.cache.spi.support.CollectionNonStrictReadWriteAccess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {


        @Autowired
        private IContactService contactService;

        @GetMapping
        public String testController(){
            return "Contacts controller works!";
        }

        @PostMapping
        public String testControllerPost(@RequestBody String name){
            return "Contacts controller POST works! " + name;
        }

        @GetMapping(value = "/testMethod")
        public String testControllerMethod(){
            return "Contacts controller with sub-route works!";
        }

        @PostMapping(value = "/get")
        public ContactDTO queryContact(@RequestBody ContactDTO contactDTO){
            return contactService.queryContact(contactDTO);
        }

        @GetMapping(value = "/getAll")
        public List<ContactDTO> queryAllContact(){
            return contactService.queryAllContacts();
        }

        @PostMapping(value = "/add")
        public int addContact(@RequestBody ContactDTO contactDTO){
            return contactService.insertContact(contactDTO);
        }

        @PutMapping(value = "/update")
        public int updateContact(@RequestBody ContactDTO contactDTO){
            return contactService.updateContact(contactDTO);
        }

        @DeleteMapping(value = "/delete")
        public int deleteContact(@RequestBody ContactDTO contactDTO){
            return contactService.deleteContact(contactDTO);
        }
    }

