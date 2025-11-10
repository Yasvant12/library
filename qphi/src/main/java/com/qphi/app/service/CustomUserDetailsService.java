package com.qphi.app.service;

import com.qphi.app.repository.LdapGroupRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.filter.AndFilter;
import org.springframework.ldap.filter.EqualsFilter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.ldap.userdetails.LdapUserDetails;
import org.springframework.security.ldap.userdetails.LdapUserDetailsImpl;
import org.springframework.stereotype.Service;

import javax.naming.InvalidNameException;
import javax.naming.NamingException;
import javax.naming.directory.Attributes;
import javax.naming.ldap.LdapName;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger log = LogManager.getLogger(CustomUserDetailsService.class);

    @Value("${ldap.user.searchBase}")
    private String searchBase;

    @Value("${spring.ldap.userid}")
    private String userId;

    @Value("${ldap.user.commonName}")
    private String userCommonName;

    @Value("${ldap.user.password}")
    private String userPassword;

    @Autowired
    private LdapGroupRepository ldapGroupRepository;

    private final LdapTemplate usersLdapTemplate;

    @Autowired
    public CustomUserDetailsService(LdapTemplate usersLdapTemplate) {
        this.usersLdapTemplate = usersLdapTemplate;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            log.info("Inside loadUserByUsername");
            AndFilter filter = new AndFilter();
            filter.and(new EqualsFilter("objectClass", "person"))
                    .and(new EqualsFilter(userId, username));
            List<LdapUserDetails> users = usersLdapTemplate.search("", filter.encode(), new LdapUserDetailsMapper());
            if (users.isEmpty()) {
                throw new UsernameNotFoundException("User not found with username: " + username);
            }
            LdapUserDetails user = users.get(0);
            List<GrantedAuthority> authorities = getUserAuthorities(user.getDn());
            return new User(username, userPassword, authorities);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

    }

    private List<GrantedAuthority> getUserAuthorities(String userDn) throws InvalidNameException {
        List<String> groupNames = ldapGroupRepository.findGroupsByMember(new LdapName(userDn));
        return groupNames.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    private class LdapUserDetailsMapper implements AttributesMapper<LdapUserDetails> {

        @Override
        public LdapUserDetails mapFromAttributes(Attributes attributes) throws NamingException {
            LdapUserDetailsImpl.Essence essence = new LdapUserDetailsImpl.Essence();
            try {
                essence.setUsername((String) attributes.get(userCommonName).get());
                essence.setDn("cn=" + attributes.get("cn").get() + "," + searchBase);
                essence.setPassword(attributes.get("userPassword").get().toString());
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
            essence.setAuthorities(Collections.emptyList());
            return essence.createUserDetails();
        }

    }
}
