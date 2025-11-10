package com.qphi.app.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.filter.AndFilter;
import org.springframework.ldap.filter.EqualsFilter;
import org.springframework.ldap.filter.Filter;
import org.springframework.stereotype.Repository;

import javax.naming.Name;
import java.util.List;

@Repository
public class LdapGroupRepositoryImpl implements LdapGroupRepositoryCustom {

    @Autowired
    private LdapTemplate ldapTemplate;

    @Override
    public List<String> findGroupsByMember(Name memberDn) {
        Filter filter = new AndFilter()
                .and(new EqualsFilter("objectClass", "groupOfNames"))
                .and(new EqualsFilter("member", memberDn.toString()));
        return ldapTemplate.search(
                "ou=groups",
                filter.encode(),
                (AttributesMapper<String>) attributes -> {
                    return (String) attributes.get("cn").get();  // Assuming 'cn' holds the group name
                }
        );
    }

}
