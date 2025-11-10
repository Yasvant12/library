package com.qphi.app.repository;

import com.qphi.app.model.ldapEntity.LdapGroup;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LdapGroupRepository extends LdapRepository<LdapGroup>, LdapGroupRepositoryCustom {
    List<LdapGroup> findAll();

    List<LdapGroup> findByMembers(List<String> members);

}
