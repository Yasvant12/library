package com.qphi.app.repository;

import javax.naming.Name;
import java.util.List;

public interface LdapGroupRepositoryCustom {
    List<String> findGroupsByMember(Name memberDn);
}
