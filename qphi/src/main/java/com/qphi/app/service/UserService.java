package com.qphi.app.service;

import com.qphi.app.model.ldapEntity.LdapGroup;
import com.qphi.app.repository.LdapGroupRepository;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private static final Logger log= LogManager.getLogger(UserService.class);

    @Autowired
    HttpSession httpSession;

    @Autowired
    private LdapGroupRepository ldapGroupRepository;

    public List<LdapGroup> getAllGroups() {
        return ldapGroupRepository.findAll();
    }

    public UserDetails getUserDetails() {
        log.info("Getting user details from session");
        return (UserDetails) httpSession.getAttribute("user");
    }

}
