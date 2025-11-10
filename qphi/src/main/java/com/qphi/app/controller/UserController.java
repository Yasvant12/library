package com.qphi.app.controller;


import com.qphi.app.model.ldapEntity.LdapGroup;
import com.qphi.app.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/user")
public class UserController {

    private static final Logger log = LogManager.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/groups")
    public ResponseEntity<List<LdapGroup>> getAllGroups() {
        List<LdapGroup> groups = userService.getAllGroups();
        if (groups.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Return 204 No Content if no groups are found
        }
        return new ResponseEntity<>(groups, HttpStatus.OK);
    }

    @GetMapping("/user")
    public ResponseEntity<UserDetails> getUser() {
        log.info("Getting user details");
        return new ResponseEntity<>(userService.getUserDetails(), HttpStatus.OK);
    }

}
