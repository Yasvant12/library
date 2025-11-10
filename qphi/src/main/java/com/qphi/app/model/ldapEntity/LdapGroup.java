package com.qphi.app.model.ldapEntity;


import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.qphi.app.config.NameSerializer;
import lombok.Data;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

import javax.naming.Name;
import java.util.List;

@Entry(base = "ou=groups", objectClasses = {"top", "groupOfNames"})
@Data
public class LdapGroup {

    @Id
    @JsonSerialize(using = NameSerializer.class)
    private Name dn;

    @Attribute(name = "cn")
    private String name;

    @Attribute(name = "member")
    private List<String> members;

}
